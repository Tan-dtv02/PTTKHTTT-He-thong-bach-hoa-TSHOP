package com.tshop.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "DonHang")
public class DonHang {
    public static final String CHO_XAC_NHAN = "Chờ xác nhận";

    @Id
    private String maDonHang;
    private LocalDate ngayDatHang;
    private String diaChiGiaoHang;
    private String trangThai;
    private double tongTien;
    private String phuongThucTT;

    @ManyToOne
    @JoinColumn(name = "KhachHangmaKhachHang")
    private KhachHang khachHang;

    @OneToMany(mappedBy = "donHang")
    private List<ChiTietDonHang> dsChiTiet = new ArrayList<>();

    public DonHang() {
    }

    public DonHang(String maDonHang, LocalDate ngayDatHang, String diaChiGiaoHang, String trangThai,
                   double tongTien, String phuongThucTT) {
        this.maDonHang = maDonHang;
        this.ngayDatHang = ngayDatHang;
        this.diaChiGiaoHang = diaChiGiaoHang;
        this.trangThai = trangThai;
        this.tongTien = tongTien;
        this.phuongThucTT = phuongThucTT;
    }

    public double tinhTongTienDonHang() {
        double tong = 0;
        for (ChiTietDonHang ct : dsChiTiet) {
            tong += ct.tinhThanhTien();
        }
        tongTien = tong;
        return tong;
    }

    public void capNhatTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getMaDonHang() { return maDonHang; }
    public void setMaDonHang(String maDonHang) { this.maDonHang = maDonHang; }
    public LocalDate getNgayDatHang() { return ngayDatHang; }
    public void setNgayDatHang(LocalDate ngayDatHang) { this.ngayDatHang = ngayDatHang; }
    public String getDiaChiGiaoHang() { return diaChiGiaoHang; }
    public void setDiaChiGiaoHang(String diaChiGiaoHang) { this.diaChiGiaoHang = diaChiGiaoHang; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public String getPhuongThucTT() { return phuongThucTT; }
    public void setPhuongThucTT(String phuongThucTT) { this.phuongThucTT = phuongThucTT; }
    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }
    public List<ChiTietDonHang> getDsChiTiet() { return dsChiTiet; }
    public void setDsChiTiet(List<ChiTietDonHang> dsChiTiet) { this.dsChiTiet = dsChiTiet; }
}
