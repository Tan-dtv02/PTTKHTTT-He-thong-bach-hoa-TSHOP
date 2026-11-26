package com.tshop.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChiTietHoaDonId implements Serializable {
    @Column(name = "HoaDonmaHoaDon")
    private String maHoaDon;

    @Column(name = "MatHangmaMatHang")
    private String maMatHang;

    public ChiTietHoaDonId() {
    }

    public ChiTietHoaDonId(String maHoaDon, String maMatHang) {
        this.maHoaDon = maHoaDon;
        this.maMatHang = maMatHang;
    }

    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }
    public String getMaMatHang() { return maMatHang; }
    public void setMaMatHang(String maMatHang) { this.maMatHang = maMatHang; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChiTietHoaDonId)) return false;
        ChiTietHoaDonId that = (ChiTietHoaDonId) o;
        return Objects.equals(maHoaDon, that.maHoaDon) && Objects.equals(maMatHang, that.maMatHang);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maHoaDon, maMatHang);
    }
}
