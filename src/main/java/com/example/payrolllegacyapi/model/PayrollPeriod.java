package com.example.payrolllegacyapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "tb_payroll_period", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"bulan", "tahun"})
})
public class PayrollPeriod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer bulan;

    private Integer tahun;

    @Column(name = "is_locked")
    private Boolean isLocked;

    public PayrollPeriod() {
    }

    public PayrollPeriod(Integer id, Integer bulan, Integer tahun, Boolean isLocked) {
        this.id = id;
        this.bulan = bulan;
        this.tahun = tahun;
        this.isLocked = isLocked;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBulan() {
        return bulan;
    }

    public void setBulan(Integer bulan) {
        this.bulan = bulan;
    }

    public Integer getTahun() {
        return tahun;
    }

    public void setTahun(Integer tahun) {
        this.tahun = tahun;
    }

    public Boolean getIsLocked() {
        return isLocked;
    }

    public void setIsLocked(Boolean isLocked) {
        this.isLocked = isLocked;
    }
}
