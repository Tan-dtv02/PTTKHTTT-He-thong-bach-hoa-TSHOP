package com.tshop.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "GioHang")
public class GioHang {
    @Id
    private String maGioHang;
    private LocalDate ngayTao;

    @OneToOne
    @JoinColumn(name = "KhachHangmaKhachHang")
    private KhachHang khachHang;

    @OneToMany(mappedBy = "gioHang")
    private List<ChiTietGioHang> dsChiTiet = new ArrayList<>();

    public double tinhTongTienGioHang() {
        double tong = 0;
        for (ChiTietGioHang ct : dsChiTiet) {
            tong += ct.tinhThanhTien();
        }
        return tong;
    }

    public String getMaGioHang() { return maGioHang; }
    public void setMaGioHang(String maGioHang) { this.maGioHang = maGioHang; }
    public LocalDate getNgayTao() { return ngayTao; }
    public void setNgayTao(LocalDate ngayTao) { this.ngayTao = ngayTao; }
    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }
    public List<ChiTietGioHang> getDsChiTiet() { return dsChiTiet; }
    public void setDsChiTiet(List<ChiTietGioHang> dsChiTiet) { this.dsChiTiet = dsChiTiet; }
}
