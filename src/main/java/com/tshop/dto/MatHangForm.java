package com.tshop.dto;

/** Du lieu nhap tu form Them mat hang (tuong ung cac o nhap cua ThemMatHangView) */
public class MatHangForm {
    private String tenMatHang;
    private String maLoaiHang;
    private String maNCC;
    private String donViTinh;
    private Double giaBan;
    private Double giaNhap;
    private Integer soLuongTon;
    private String moTa;

    public String getTenMatHang() { return tenMatHang; }
    public void setTenMatHang(String tenMatHang) { this.tenMatHang = tenMatHang; }
    public String getMaLoaiHang() { return maLoaiHang; }
    public void setMaLoaiHang(String maLoaiHang) { this.maLoaiHang = maLoaiHang; }
    public String getMaNCC() { return maNCC; }
    public void setMaNCC(String maNCC) { this.maNCC = maNCC; }
    public String getDonViTinh() { return donViTinh; }
    public void setDonViTinh(String donViTinh) { this.donViTinh = donViTinh; }
    public Double getGiaBan() { return giaBan; }
    public void setGiaBan(Double giaBan) { this.giaBan = giaBan; }
    public Double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(Double giaNhap) { this.giaNhap = giaNhap; }
    public Integer getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(Integer soLuongTon) { this.soLuongTon = soLuongTon; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
}
