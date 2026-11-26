package com.tshop.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChiTietDonHangId implements Serializable {
    @Column(name = "DonHangmaDonHang")
    private String maDonHang;

    @Column(name = "MatHangmaMatHang")
    private String maMatHang;

    public ChiTietDonHangId() {
    }

    public ChiTietDonHangId(String maDonHang, String maMatHang) {
        this.maDonHang = maDonHang;
        this.maMatHang = maMatHang;
    }

    public String getMaDonHang() { return maDonHang; }
    public void setMaDonHang(String maDonHang) { this.maDonHang = maDonHang; }
    public String getMaMatHang() { return maMatHang; }
    public void setMaMatHang(String maMatHang) { this.maMatHang = maMatHang; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChiTietDonHangId)) return false;
        ChiTietDonHangId that = (ChiTietDonHangId) o;
        return Objects.equals(maDonHang, that.maDonHang) && Objects.equals(maMatHang, that.maMatHang);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maDonHang, maMatHang);
    }
}
