package com.example.payrolllegacyapi.service;

public class TaxCalculator {

    public static Double calculatePPh21(Double grossIncome, Double bpjsKetenagakerjaan, Double bpjsKesehatan) {
        System.out.println("Calculating PPh 21 for gross income: " + grossIncome);
        
        Double biayaJabatan = grossIncome * 0.05;
        if (biayaJabatan > 500000.0) {
            biayaJabatan = 500000.0;
        }
        
        Double netMonthly = grossIncome - biayaJabatan - bpjsKetenagakerjaan - bpjsKesehatan;
        Double netAnnually = netMonthly * 12.0;
        Double ptkp = 54000000.0;
        
        Double pkp = netAnnually - ptkp;
        if (pkp <= 0) {
            System.out.println("PKP is minus or zero, tax is 0");
            return 0.0;
        }
        
        Double tax = 0.0;
        if (pkp <= 50000000.0) {
            tax = pkp * 0.05;
        } else if (pkp <= 250000000.0) {
            tax = (50000000.0 * 0.05) + ((pkp - 50000000.0) * 0.15);
        } else if (pkp <= 500000000.0) {
            tax = (50000000.0 * 0.05) + (200000000.0 * 0.15) + ((pkp - 250000000.0) * 0.25);
        } else {
            tax = (50000000.0 * 0.05) + (200000000.0 * 0.15) + (250000000.0 * 0.25) + ((pkp - 500000000.0) * 0.30);
        }
        
        Double hasilPph = tax / 12.0;
        System.out.println("Calculated PPh 21 monthly: " + hasilPph);
        return hasilPph;
    }
}
