package com.example.payrolllegacyapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "tb_employee_salary")
public class EmployeeSalary {

    @Id
    private String id;

    private String nama;

    private String department;

    @Column(name = "gaji_pokok")
    private BigDecimal gaji_pokok;

    @Column(name = "tunjangan_tetap")
    private BigDecimal tunjangan_tetap;

    @Column(name = "ptkp")
    private BigDecimal ptkp;

    public EmployeeSalary() {
    }

    public EmployeeSalary(String id, String nama, String department, BigDecimal gaji_pokok, BigDecimal tunjangan_tetap, BigDecimal ptkp) {
        this.id = id;
        this.nama = nama;
        this.department = department;
        this.gaji_pokok = gaji_pokok;
        this.tunjangan_tetap = tunjangan_tetap;
        this.ptkp = ptkp;
    }

    public String getId() { 
        return id; 
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public BigDecimal getGaji_pokok() {
        return gaji_pokok;
    }

    public void setGaji_pokok(BigDecimal gaji_pokok) {
        this.gaji_pokok = gaji_pokok;
    }

    public BigDecimal getTunjangan_tetap() {
        return tunjangan_tetap;
    }

    public void setTunjangan_tetap(BigDecimal tunjangan_tetap) {
        this.tunjangan_tetap = tunjangan_tetap;
    }

    public BigDecimal getPtkp() {
        return ptkp;
    }

    public void setPtkp(BigDecimal ptkp) {
        this.ptkp = ptkp;
    }
}
