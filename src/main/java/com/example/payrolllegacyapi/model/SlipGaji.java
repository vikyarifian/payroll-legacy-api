package com.example.payrolllegacyapi.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_slip_gaji")
public class SlipGaji {

    @Id
    private String id;

    @Column(name = "employee_id")
    private String employee_id;

    @Column(name = "period_id")
    private Integer period_id;

    @Column(name = "gaji_pokok")
    private Double gaji_pokok;

    @Column(name = "tunjangan_tetap")
    private Double tunjangan_tetap;

    @Column(name = "lembur_pay")
    private Double lembur_pay;

    @Column(name = "bpjs_ketenagakerjaan")
    private Double bpjs_ketenagakerjaan;

    @Column(name = "bpjs_kesehatan")
    private Double bpjs_kesehatan;

    private Double pph21;

    @Column(name = "take_home_pay")
    private Double take_home_pay;

    @Column(name = "created_at")
    private LocalDateTime created_at;

    public SlipGaji() {
    }

    public SlipGaji(String id, String employee_id, Integer period_id, Double gaji_pokok, Double tunjangan_tetap, Double lembur_pay, Double bpjs_ketenagakerjaan, Double bpjs_kesehatan, Double pph21, Double take_home_pay, LocalDateTime created_at) {
        this.id = id;
        this.employee_id = employee_id;
        this.period_id = period_id;
        this.gaji_pokok = gaji_pokok;
        this.tunjangan_tetap = tunjangan_tetap;
        this.lembur_pay = lembur_pay;
        this.bpjs_ketenagakerjaan = bpjs_ketenagakerjaan;
        this.bpjs_kesehatan = bpjs_kesehatan;
        this.pph21 = pph21;
        this.take_home_pay = take_home_pay;
        this.created_at = created_at;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(String employee_id) {
        this.employee_id = employee_id;
    }

    public Integer getPeriod_id() {
        return period_id;
    }

    public void setPeriod_id(Integer period_id) {
        this.period_id = period_id;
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

    public Double getLembur_pay() {
        return lembur_pay;
    }

    public void setLembur_pay(Double lembur_pay) {
        this.lembur_pay = lembur_pay;
    }

    public Double getBpjs_ketenagakerjaan() {
        return bpjs_ketenagakerjaan;
    }

    public void setBpjs_ketenagakerjaan(Double bpjs_ketenagakerjaan) {
        this.bpjs_ketenagakerjaan = bpjs_ketenagakerjaan;
    }

    public Double getBpjs_kesehatan() {
        return bpjs_kesehatan;
    }

    public void setBpjs_kesehatan(Double bpjs_kesehatan) {
        this.bpjs_kesehatan = bpjs_kesehatan;
    }

    public Double getPph21() {
        return pph21;
    }

    public void setPph21(Double pph21) {
        this.pph21 = pph21;
    }

    public Double getTake_home_pay() {
        return take_home_pay;
    }

    public void setTake_home_pay(Double take_home_pay) {
        this.take_home_pay = take_home_pay;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}
