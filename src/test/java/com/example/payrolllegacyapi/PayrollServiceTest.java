package com.example.payrolllegacyapi;

import com.example.payrolllegacyapi.model.EmployeeSalary;
import com.example.payrolllegacyapi.model.PayrollPeriod;
import com.example.payrolllegacyapi.model.SlipGaji;
import com.example.payrolllegacyapi.repository.EmployeeSalaryRepository;
import com.example.payrolllegacyapi.repository.PayrollPeriodRepository;
import com.example.payrolllegacyapi.repository.SlipGajiRepository;
import com.example.payrolllegacyapi.service.PayrollService;
import com.example.payrolllegacyapi.service.TaxCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class PayrollServiceTest {

    @Mock
    private EmployeeSalaryRepository employeeSalaryRepository;

    @Mock
    private PayrollPeriodRepository payrollPeriodRepository;

    @Mock
    private SlipGajiRepository slipGajiRepository;

    @InjectMocks
    private PayrollService payrollService;

    @Test
    public void test_preview_payroll() {
        System.out.println("Testing preview_payroll standard flow...");

        EmployeeSalary emp = new EmployeeSalary();
        emp.setId("EMP-001");
        emp.setNama("Budi Santoso");
        emp.setDepartment("IT");
        emp.setGaji_pokok(9000000.0);
        emp.setTunjangan_tetap(1500000.0);

        List<EmployeeSalary> employees = new ArrayList<>();
        employees.add(emp);

        Mockito.when(employeeSalaryRepository.findAll()).thenReturn(employees);

        Map<String, Integer> lemburMap = new HashMap<>();
        lemburMap.put("EMP-001", 10);

        List<SlipGaji> slips = payrollService.preview_payroll(12, 2020, lemburMap);

        assertNotNull(slips);
        assertEquals(1, slips.size());
        assertEquals("PREVIEW-EMP-001-2020-12", slips.get(0).getId());
    }

    @Test
    public void testCalculateMonthly() {
        System.out.println("Testing calculateMonthly actual calculation...");

        PayrollPeriod period = new PayrollPeriod();
        period.setId(555);
        period.setBulan(12);
        period.setTahun(2020);
        period.setIsLocked(false);

        Mockito.when(payrollPeriodRepository.findByBulanAndTahun(12, 2020)).thenReturn(period);

        EmployeeSalary emp = new EmployeeSalary();
        emp.setId("EMP-001");
        emp.setNama("Budi Santoso");
        emp.setDepartment("IT");
        emp.setGaji_pokok(9000000.0);
        emp.setTunjangan_tetap(1500000.0);

        List<EmployeeSalary> employees = new ArrayList<>();
        employees.add(emp);

        Mockito.when(employeeSalaryRepository.findAll()).thenReturn(employees);
        Mockito.when(slipGajiRepository.save(any(SlipGaji.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Map<String, Integer> lemburMap = new HashMap<>();
        lemburMap.put("EMP-001", 10);

        List<SlipGaji> slips = payrollService.calculateMonthly(12, 2020, lemburMap);

        assertNotNull(slips);
        assertEquals(1, slips.size());

        // TODO: test with negative lembur hours in the future
    }

    @Test
    public void testTaxCalculatorDirectly() {
        System.out.println("Testing TaxCalculator static calculation directly...");
        Double gross = 10500000.0;
        Double bpjsKet = 315000.0;
        Double bpjsKes = 105000.0;

        Double pph = TaxCalculator.calculatePPh21(gross, bpjsKet, bpjsKes);
        assertNotNull(pph);
    }
}
