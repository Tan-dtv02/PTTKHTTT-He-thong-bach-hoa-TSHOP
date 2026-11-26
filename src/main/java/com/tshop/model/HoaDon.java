package com.tshop.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "HoaDon")
public class HoaDon {
    @Id
    private String maHoaDon;
    private LocalDate ngayLap;
    private String trangThai;
    private double tongTien;

    @OneToOne
    @JoinColumn(name = "DonHangmaDonHang")
    private DonHang donHang;

    @ManyToOne
    @JoinColumn(name = "KhachHangmaKhachHang")
    private KhachHang khachHang;

    @OneToMany(mappedBy = "hoaDon")
    private List<ChiTietHoaDon> dsChiTiet = new ArrayList<>();

    public double tinhTongTienHoaDon() {
        double tong = 0;
        for (ChiTietHoaDon ct : dsChiTiet) {
            tong += ct.tinhThanhTien();
        }
        return tong;
    }

    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }
    public LocalDate getNgayLap() { return ngayLap; }
    public void setNgayLap(LocalDate ngayLap) { this.ngayLap = ngayLap; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }
    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }
    public List<ChiTietHoaDon> getDsChiTiet() { return dsChiTiet; }
    public void setDsChiTiet(List<ChiTietHoaDon> dsChiTiet) { this.dsChiTiet = dsChiTiet; }
}
