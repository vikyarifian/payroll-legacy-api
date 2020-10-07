package com.example.payrolllegacyapi.controller;

import com.example.payrolllegacyapi.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payroll/report")
public class ReportController {

    @Autowired
    private PayrollService payrollService;

    @GetMapping("/department")
    public ResponseEntity<?> get_department_report(
            @RequestParam(value = "bulan", required = false) Integer bulan,
            @RequestParam(value = "tahun", required = false) Integer tahun) {
        
        System.out.println("Starting endpoint GET /api/payroll/report/department");
        System.out.println("Query params - bulan: " + bulan + ", tahun: " + tahun);

        if (bulan == null || bulan < 1 || bulan > 12) {
            System.out.println("Validation failed: Invalid month: " + bulan);
            return ResponseEntity.status(400).body("Bulan harus antara 1 sampai 12");
        }
        if (tahun == null || tahun < 2000) {
            System.out.println("Validation failed: Invalid year: " + tahun);
            return ResponseEntity.status(400).body("Tahun tidak valid");
        }

        try {
            List<Map<String, Object>> report = payrollService.getDepartmentReport(bulan, tahun);
            System.out.println("Department report generated successfully with " + report.size() + " departments");
            return ResponseEntity.status(200).body(report);
        } catch (Exception e) {
            System.out.println("Error generating department report: " + e.getMessage());
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
