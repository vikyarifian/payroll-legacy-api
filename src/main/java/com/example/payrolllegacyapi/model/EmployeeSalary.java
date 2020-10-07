package com.example.payrolllegacyapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tb_employee_salary")
public class EmployeeSalary {

    @Id
    private String id;

    private String nama;

    private String department;

    @Column(name = "gaji_pokok")
    private Double gaji_pokok;

    @Column(name = "tunjangan_tetap")
    private Double tunjangan_tetap;

    public EmployeeSalary() {
    }

    public EmployeeSalary(String id, String nama, String department, Double gaji_pokok, Double tunjangan_tetap) {
        this.id = id;
        this.nama = nama;
        this.department = department;
        this.gaji_pokok = gaji_pokok;
        this.tunjangan_tetap = tunjangan_tetap;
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

    public Double getGaji_pokok() {
        return gaji_pokok;
    }

    public void setGaji_pokok(Double gaji_pokok) {
        this.gaji_pokok = gaji_pokok;
    }

    public Double getTunjangan_tetap() {
        return tunjangan_tetap;
    }

    public void setTunjangan_tetap(Double tunjangan_tetap) {
        this.tunjangan_tetap = tunjangan_tetap;
    }
}
