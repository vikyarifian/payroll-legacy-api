package com.example.payrolllegacyapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        System.out.println("Starting Payroll Legacy API Application...");
        SpringApplication.run(Application.class, args);
        System.out.println("Payroll Legacy API Application successfully started on port 8080");
    }
}
