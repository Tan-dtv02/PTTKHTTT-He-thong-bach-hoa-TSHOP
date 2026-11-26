package com.tshop.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChiTietGioHangId implements Serializable {
    @Column(name = "GioHangmaGioHang")
    private String maGioHang;

    @Column(name = "MatHangmaMatHang")
    private String maMatHang;

    public ChiTietGioHangId() {
    }

    public ChiTietGioHangId(String maGioHang, String maMatHang) {
        this.maGioHang = maGioHang;
        this.maMatHang = maMatHang;
    }

    public String getMaGioHang() { return maGioHang; }
    public void setMaGioHang(String maGioHang) { this.maGioHang = maGioHang; }
    public String getMaMatHang() { return maMatHang; }
    public void setMaMatHang(String maMatHang) { this.maMatHang = maMatHang; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChiTietGioHangId)) return false;
        ChiTietGioHangId that = (ChiTietGioHangId) o;
        return Objects.equals(maGioHang, that.maGioHang) && Objects.equals(maMatHang, that.maMatHang);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maGioHang, maMatHang);
    }
}
