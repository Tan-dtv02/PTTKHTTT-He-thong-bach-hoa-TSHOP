package com.tshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ChiTietHoaDon")
public class ChiTietHoaDon {
    @EmbeddedId
    private ChiTietHoaDonId id = new ChiTietHoaDonId();

    @ManyToOne
    @MapsId("maHoaDon")
    @JoinColumn(name = "HoaDonmaHoaDon")
    private HoaDon hoaDon;

    @ManyToOne
    @MapsId("maMatHang")
    @JoinColumn(name = "MatHangmaMatHang")
    private MatHang matHang;

    private int soLuong;
    private double donGia;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(int soLuong, double donGia) {
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public double tinhThanhTien() {
        return soLuong * donGia;
    }

    public ChiTietHoaDonId getId() { return id; }
    public void setId(ChiTietHoaDonId id) { this.id = id; }
    public HoaDon getHoaDon() { return hoaDon; }
    public void setHoaDon(HoaDon hoaDon) { this.hoaDon = hoaDon; }
    public MatHang getMatHang() { return matHang; }
    public void setMatHang(MatHang matHang) { this.matHang = matHang; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
