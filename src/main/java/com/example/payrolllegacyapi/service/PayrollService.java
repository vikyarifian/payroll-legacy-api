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
        System.out.println(