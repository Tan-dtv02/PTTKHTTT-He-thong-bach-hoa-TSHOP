package com.tshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MatHang")
public class MatHang {
    public static final String CON_HANG = "Còn hàng";
    public static final String HET_HANG = "Hết hàng";
    public static final String NGUNG_KINH_DOANH = "Ngừng kinh doanh";

    @Id
    private String maMatHang;
    private String tenMatHang;
    private String moTa;
    private String donViTinh;
    private double giaBan;
    private double giaNhap;
    private int soLuongTon;
    private String trangThai;
    private String hinhAnh;

    @ManyToOne
    @JoinColumn(name = "LoaiHangmaLoaiHang")
    private LoaiHang loaiHang;

    @ManyToOne
    @JoinColumn(name = "NhaCungCapmaNCC")
    private NhaCungCap nhaCungCap;

    public MatHang() {
    }

    public MatHang(String maMatHang, String tenMatHang, String moTa, String donViTinh, double giaBan,
                   double giaNhap, int soLuongTon, String hinhAnh, String trangThai) {
        this.maMatHang = maMatHang;
        this.tenMatHang = tenMatHang;
        this.moTa = moTa;
        this.donViTinh = donViTinh;
        this.giaBan = giaBan;
        this.giaNhap = giaNhap;
        this.soLuongTon = soLuongTon;
        this.hinhAnh = hinhAnh;
        this.trangThai = trangThai;
    }

    /** Kiem tra con du ton kho de ban soLuong san pham */
    public boolean kiemTraTonKho(int soLuong) {
        return soLuongTon >= soLuong;
    }

    /** Tru ton kho sau khi dat hang, het hang thi doi trang thai */
    public void capNhatSoLuongTon(int soLuong) {
        soLuongTon = soLuongTon - soLuong;
        if (soLuongTon <= 0) {
            soLuongTon = 0;
            trangThai = HET_HANG;
        }
    }

    public String getMaMatHang() { return maMatHang; }
    public void setMaMatHang(String maMatHang) { this.maMatHang = maMatHang; }
    public String getTenMatHang() { return tenMatHang; }
    public void setTenMatHang(String tenMatHang) { this.tenMatHang = tenMatHang; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public String getDonViTinh() { return donViTinh; }
    public void setDonViTinh(String donViTinh) { this.donViTinh = donViTinh; }
    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) { this.giaBan = giaBan; }
    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }
    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
    public LoaiHang getLoaiHang() { return loaiHang; }
    public void setLoaiHang(LoaiHang loaiHang) { this.loaiHang = loaiHang; }
    public NhaCungCap getNhaCungCap() { return nhaCungCap; }
    public void setNhaCungCap(NhaCungCap nhaCungCap) { this.nhaCungCap = nhaCungCap; }
}
