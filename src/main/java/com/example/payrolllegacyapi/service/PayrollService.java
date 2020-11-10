package com.example.payrolllegacyapi.service;

import com.example.payrolllegacyapi.model.EmployeeSalary;
import com.example.payrolllegacyapi.model.PayrollPeriod;
import com.example.payrolllegacyapi.model.SlipGaji;
import com.example.payrolllegacyapi.repository.EmployeeSalaryRepository;
import com.example.payrolllegacyapi.repository.PayrollPeriodRepository;
import com.example.payrolllegacyapi.repository.SlipGajiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PayrollService {

    @Autowired
    private EmployeeSalaryRepository employeeSalaryRepository;

    @Autowired
    private PayrollPeriodRepository payrollPeriodRepository;

    @Autowired
    private SlipGajiRepository slipGajiRepository;

    @Transactional
    public List<SlipGaji> calculateMonthly(Integer bulan, Integer tahun, Map<String, Integer> lemburMap) {
        System.out.println("Processing actual payroll calculation for period: " + bulan + "-" + tahun);
        
        PayrollPeriod period = payrollPeriodRepository.findByBulanAndTahun(bulan, tahun);
        if (period == null) {
            period = new PayrollPeriod();
            period.setBulan(bulan);
            period.setTahun(tahun);
            period.setIsLocked(false);
            period = payrollPeriodRepository.save(period);
        } else {
            if (period.getIsLocked()) {
                throw new RuntimeException("Payroll period is locked and cannot be recalculated");
            }
            // Propagate delete exception to prevent unexpected rollback and confusing errors on subsequent saves
            slipGajiRepository.deleteByPeriodId(period.getId());
        }

        List<EmployeeSalary> employees = employeeSalaryRepository.findAll();
        List<SlipGaji> resultList = new ArrayList<>();

        for (EmployeeSalary emp : employees) {
            Integer lemburHours = lemburMap.getOrDefault(emp.getId(), 0);
            SlipGaji slip = calculateSlip(emp, bulan, tahun, lemburHours, period.getId(), false);
            
            SlipGaji savedSlip = slipGajiRepository.save(slip);
            resultList.add(savedSlip);
        }

        return resultList;
    }

    public List<SlipGaji> previewPayroll(Integer bulan, Integer tahun, Map<String, Integer> lemburMap) {
        System.out.println("Processing payroll preview for period: " + bulan + "-" + tahun);
        
        List<EmployeeSalary> employees = employeeSalaryRepository.findAll();
        List<SlipGaji> resultList = new ArrayList<>();

        for (EmployeeSalary emp : employees) {
            Integer lemburHours = lemburMap.getOrDefault(emp.getId(), 0);
            SlipGaji slip = calculateSlip(emp, bulan, tahun, lemburHours, 0, true);
            resultList.add(slip);
        }

        return resultList;
    }

    @Transactional
    public PayrollPeriod lockPeriod(Integer bulan, Integer tahun) {
        System.out.println("Locking payroll period: " + bulan + "-" + tahun);
        
        PayrollPeriod period = payrollPeriodRepository.findByBulanAndTahun(bulan, tahun);
        if (period == null) {
            period = new PayrollPeriod();
            period.setBulan(bulan);
            period.setTahun(tahun);
            period.setIsLocked(true);
            return payrollPeriodRepository.save(period);
        }
        
        period.setIsLocked(true);
        return payrollPeriodRepository.save(period);
    }

    public List<SlipGaji> getHistoryByEmployee(String employeeId, Integer year) {
        System.out.println("Fetching payroll history for employee: " + employeeId + ", year: " + year);
        if (year != null) {
            return slipGajiRepository.findByEmployeeIdAndYear(employeeId, year);
        } else {
            return slipGajiRepository.findByEmployeeId(employeeId);
        }
    }

    public List<Map<String, Object>> getDepartmentReport(Integer bulan, Integer tahun) {
        System.out.println("Generating department report for: " + bulan + "-" + tahun);
        
        PayrollPeriod period = payrollPeriodRepository.findByBulanAndTahun(bulan, tahun);
        if (period == null) {
            return new ArrayList<>();
        }

        List<SlipGaji> slips = slipGajiRepository.findByPeriodId(period.getId());
        Map<String, BigDecimal> deptTotalSalary = new HashMap<>();
        Map<String, Integer> deptEmployeeCount = new HashMap<>();

        for (SlipGaji slip : slips) {
            Optional<EmployeeSalary> empOpt = employeeSalaryRepository.findById(slip.getEmployee_id());
            String dept = "UNKNOWN";
            if (empOpt.isPresent()) {
                EmployeeSalary emp = empOpt.get();
                if (emp.getDepartment() != null && !emp.getDepartment().trim().isEmpty()) {
                    dept = emp.getDepartment();
                }
            }

            BigDecimal totalSal = deptTotalSalary.getOrDefault(dept, BigDecimal.ZERO);
            deptTotalSalary.put(dept, totalSal.add(slip.getTake_home_pay()));

            Integer count = deptEmployeeCount.getOrDefault(dept, 0);
            deptEmployeeCount.put(dept, count + 1);
        }

        List<Map<String, Object>> report = new ArrayList<>();
        for (String dept : deptTotalSalary.keySet()) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("department", dept);
            entry.put("totalTakeHomePay", deptTotalSalary.get(dept));
            entry.put("employeeCount", deptEmployeeCount.get(dept));
            report.add(entry);
        }

        return report;
    }

    private SlipGaji calculateSlip(EmployeeSalary emp, Integer bulan, Integer tahun, Integer lemburHours, Integer periodId, boolean isPreview) {
        BigDecimal gajiPokok = emp.getGaji_pokok() != null ? emp.getGaji_pokok() : BigDecimal.ZERO;
        BigDecimal tunjanganTetap = emp.getTunjangan_tetap() != null ? emp.getTunjangan_tetap() : BigDecimal.ZERO;

        BigDecimal lemburPay = BigDecimal.ZERO;
        if (lemburHours != null && lemburHours > 0) {
            BigDecimal hourlyRate = gajiPokok.divide(new BigDecimal("173"), 2, RoundingMode.HALF_UP);
            lemburPay = hourlyRate.multiply(new BigDecimal(lemburHours)).multiply(new BigDecimal("1.5"));
        }

        BigDecimal bpjsKetenagakerjaan = gajiPokok.multiply(new BigDecimal("0.03")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal bpjsKesehatanRaw = gajiPokok.multiply(new BigDecimal("0.01"));
        BigDecimal bpjsKesehatanCap = new BigDecimal("120000.00");
        BigDecimal bpjsKesehatan = bpjsKesehatanRaw.compareTo(bpjsKesehatanCap) > 0 ? bpjsKesehatanCap : bpjsKesehatanRaw;
        bpjsKesehatan = bpjsKesehatan.setScale(2, RoundingMode.HALF_UP);

        BigDecimal grossIncome = gajiPokok.add(tunjanganTetap).add(lemburPay);

        BigDecimal ptkp = emp.getPtkp();
        if (ptkp == null) {
            ptkp = new BigDecimal("54000000.00");
        }

        BigDecimal pph21 = TaxCalculator.calculatePPh21(grossIncome, bpjsKetenagakerjaan, ptkp);

        BigDecimal takeHomePay = grossIncome.subtract(bpjsKetenagakerjaan).subtract(bpjsKesehatan).subtract(pph21);

        SlipGaji slip = new SlipGaji();
        String prefix = isPreview ? "PREVIEW-" : "SLIP-";
        slip.setId(prefix + emp.getId() + "-" + tahun + "-" + (bulan < 10 ? "0" + bulan : String.valueOf(bulan)));
        slip.setEmployee_id(emp.getId());
        slip.setPeriod_id(periodId);
        slip.setGaji_pokok(gajiPokok);
        slip.setTunjangan_tetap(tunjanganTetap);
        slip.setLembur_pay(lemburPay);
        slip.setBpjs_ketenagakerjaan(bpjsKetenagakerjaan);
        slip.setBpjs_kesehatan(bpjsKesehatan);
        slip.setPph21(pph21);
        slip.setTake_home_pay(takeHomePay);
        slip.setCreated_at(LocalDateTime.now());
        slip.setNew(true);

        return slip;
    }
}
