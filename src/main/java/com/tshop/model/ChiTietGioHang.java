package com.tshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ChiTietGioHang")
public class ChiTietGioHang {
    @EmbeddedId
    private ChiTietGioHangId id = new ChiTietGioHangId();

    @ManyToOne
    @MapsId("maGioHang")
    @JoinColumn(name = "GioHangmaGioHang")
    private GioHang gioHang;

    @ManyToOne
    @MapsId("maMatHang")
    @JoinColumn(name = "MatHangmaMatHang")
    private MatHang matHang;

    private int soLuong;
    private double donGia;

    public ChiTietGioHang() {
    }

    public ChiTietGioHang(int soLuong, double donGia) {
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public double tinhThanhTien() {
        return soLuong * donGia;
    }

    public ChiTietGioHangId getId() { return id; }
    public void setId(ChiTietGioHangId id) { this.id = id; }
    public GioHang getGioHang() { return gioHang; }
    public void setGioHang(GioHang gioHang) { this.gioHang = gioHang; }
    public MatHang getMatHang() { return matHang; }
    public void setMatHang(MatHang matHang) { this.matHang = matHang; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
