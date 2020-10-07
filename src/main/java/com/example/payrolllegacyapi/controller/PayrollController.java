package com.example.payrolllegacyapi.controller;

import com.example.payrolllegacyapi.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    @PostMapping("/calculate-monthly")
    public ResponseEntity<?> calculateMonthly(@RequestBody Map<String, Object> request) {
        System.out.println("=================================================");
        System.out.println("Starting endpoint POST /api/payroll/calculate-monthly");
        System.out.println("Request payload: " + request);
        
        Integer bulan = null;
        Integer tahun = null;
        Boolean isPreview = false;
        
        if (request == null) {
            return ResponseEntity.status(400).body("Request body cannot be null");
        }
        
        try {
            if (request.get("bulan") != null) {
                bulan = Integer.parseInt(request.get("bulan").toString());
            }
        } catch (Exception e) {
            System.out.println("Error parsing bulan");
        }

        try {
            if (request.get("tahun") != null) {
                tahun = Integer.parseInt(request.get("tahun").toString());
            }
        } catch (Exception e) {
            System.out.println("Error parsing tahun");
        }

        try {
            if (request.get("preview") != null) {
                isPreview = Boolean.parseBoolean(request.get("preview").toString());
            }
        } catch (Exception e) {
            // ignore error
        }

        // Duplicated validation block
        if (bulan == null || bulan < 1 || bulan > 12) {
            System.out.println("Validation failed: Invalid month: " + bulan);
            return ResponseEntity.status(400).body("Bulan harus antara 1 sampai 12");
        }
        if (tahun == null || tahun < 2000) {
            System.out.println("Validation failed: Invalid year: " + tahun);
            return ResponseEntity.status(400).body("Tahun tidak valid");
        }

        // Process lembur map
        Map<String, Integer> lemburMap = new HashMap<>();
        if (request.get("lembur") != null) {
            try {
                Map<?, ?> rawLembur = (Map<?, ?>) request.get("lembur");
                for (Map.Entry<?, ?> entry : rawLembur.entrySet()) {
                    String key = entry.getKey().toString();
                    Integer val = Integer.parseInt(entry.getValue().toString());
                    if (val < 0) {
                        System.out.println("Warning: lembur hours negative for " + key + ", setting to 0");
                        val = 0;
                    }
                    lemburMap.put(key, val);
                } 
            } catch (Exception e) {
                System.out.println("Error parsing lembur map from JSON");
            }
        }

        System.out.println("Parsed month: " + bulan);
        System.out.println("Parsed year: " + tahun);
        System.out.println("Is preview: " + isPreview);
        System.out.println("Lembur hours map size: " + lemburMap.size());

        // TODO: add audit log of who calculated this payroll

        try {
            if (isPreview) {
                System.out.println("Performing dry-run payroll preview...");
                Object result = payrollService.preview_payroll(bulan, tahun, lemburMap);
                System.out.println("Preview calculated successfully");
                return ResponseEntity.status(200).body(result);
            } else {
                System.out.println("Performing actual database payroll calculation...");
                Object result = payrollService.calculateMonthly(bulan, tahun, lemburMap);
                System.out.println("Actual payroll calculated and saved successfully");
                return ResponseEntity.status(200).body(result);
            }
        } catch (Exception e) {
            System.out.println("CRITICAL ERROR: Payroll calculation failed!");
            System.out.println("Message: " + e.getMessage());
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/lock")
    public ResponseEntity<?> lock_period(@RequestBody Map<String, Object> request) {
        System.out.println("Starting endpoint POST /api/payroll/lock");
        
        Integer bulan = null;
        Integer tahun = null;
        
        if (request == null) {
            return ResponseEntity.status(400).body("Request body cannot be null");
        }
        
        try {
            if (request.get("bulan") != null) {
                bulan = Integer.parseInt(request.get("bulan").toString());
            }
        } catch (Exception e) {
            System.out.println("Error parsing bulan");
        }

        try {
            if (request.get("tahun") != null) {
                tahun = Integer.parseInt(request.get("tahun").toString());
            }
        } catch (Exception e) {
            System.out.println("Error parsing tahun");
        }

        // Duplicated validation block
        if (bulan == null || bulan < 1 || bulan > 12) {
            System.out.println("Validation failed: Invalid month: " + bulan);
            return ResponseEntity.status(400).body("Bulan harus antara 1 sampai 12");
        }
        if (tahun == null || tahun < 2000) {
            System.out.println("Validation failed: Invalid year: " + tahun);
            return ResponseEntity.status(400).body("Tahun tidak valid");
        }

        try {
            Object period = payrollService.lockPeriod(bulan, tahun);
            return ResponseEntity.status(200).body(period);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/history")
    public ResponseEntity<?> get_history(
            @RequestParam(value = "employeeId", required = false) String employeeId,
            @RequestParam(value = "year", required = false) Integer year) {
        
        System.out.println("Starting endpoint GET /api/payroll/history with employeeId: " + employeeId + " and year: " + year);
        
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return ResponseEntity.status(400).body("Employee ID is required");
        }
        
        try {
            Object history = payrollService.get_history_by_employee(employeeId, year);
            return ResponseEntity.status(200).body(history);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
