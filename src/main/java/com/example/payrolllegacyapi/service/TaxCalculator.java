package com.example.payrolllegacyapi.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxCalculator {

    public static BigDecimal calculatePPh21(BigDecimal grossIncome, BigDecimal bpjsKetenagakerjaan, BigDecimal ptkp) {
        System.out.println("Calculating PPh 21 for gross income: " + grossIncome);
        
        BigDecimal biayaJabatan = grossIncome.multiply(new BigDecimal("0.05"));
        BigDecimal maxBiayaJabatan = new BigDecimal("500000.0");
        if (biayaJabatan.compareTo(maxBiayaJabatan) > 0) {
            biayaJabatan = maxBiayaJabatan;
        }
        
        // Net monthly income. Employee BPJS Kesehatan contribution is NOT tax-deductible under PPh 21.
        BigDecimal netMonthly = grossIncome.subtract(biayaJabatan).subtract(bpjsKetenagakerjaan);
        BigDecimal netAnnually = netMonthly.multiply(new BigDecimal("12.0"));
        
        BigDecimal pkp = netAnnually.subtract(ptkp);
        if (pkp.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("PKP is minus or zero, tax is 0");
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        
        BigDecimal tax = BigDecimal.ZERO;
        BigDecimal bracket1 = new BigDecimal("50000000.0");
        BigDecimal bracket2 = new BigDecimal("250000000.0");
        BigDecimal bracket3 = new BigDecimal("500000000.0");
        
        if (pkp.compareTo(bracket1) <= 0) {
            tax = pkp.multiply(new BigDecimal("0.05"));
        } else if (pkp.compareTo(bracket2) <= 0) {
            tax = bracket1.multiply(new BigDecimal("0.05"))
                    .add(pkp.subtract(bracket1).multiply(new BigDecimal("0.15")));
        } else if (pkp.compareTo(bracket3) <= 0) {
            tax = bracket1.multiply(new BigDecimal("0.05"))
                    .add(new BigDecimal("200000000.0").multiply(new BigDecimal("0.15")))
                    .add(pkp.subtract(bracket2).multiply(new BigDecimal("0.25")));
        } else {
            tax = bracket1.multiply(new BigDecimal("0.05"))
                    .add(new BigDecimal("200000000.0").multiply(new BigDecimal("0.15")))
                    .add(new BigDecimal("250000000.0").multiply(new BigDecimal("0.25")))
                    .add(pkp.subtract(bracket3).multiply(new BigDecimal("0.30")));
        }
        
        BigDecimal monthlyTax = tax.divide(new BigDecimal("12.0"), 2, RoundingMode.HALF_UP);
        System.out.println("Calculated PPh 21 monthly: " + monthlyTax);
        return monthlyTax;
    }
}
