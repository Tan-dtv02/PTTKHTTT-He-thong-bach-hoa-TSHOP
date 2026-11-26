package com.tshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "LoaiHang")
public class LoaiHang {
    @Id
    private String maLoaiHang;
    private String tenLoaiHang;
    private String moTa;

    public LoaiHang() {
    }

    public LoaiHang(String maLoaiHang, String tenLoaiHang, String moTa) {
        this.maLoaiHang = maLoaiHang;
        this.tenLoaiHang = tenLoaiHang;
        this.moTa = moTa;
    }

    public String getMaLoaiHang() { return maLoaiHang; }
    public void setMaLoaiHang(String maLoaiHang) { this.maLoaiHang = maLoaiHang; }
    public String getTenLoaiHang() { return tenLoaiHang; }
    public void setTenLoaiHang(String tenLoaiHang) { this.tenLoaiHang = tenLoaiHang; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
}
