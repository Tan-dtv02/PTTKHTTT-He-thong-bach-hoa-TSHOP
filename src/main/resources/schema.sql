SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS ChiTietHoaDon;
DROP TABLE IF EXISTS HoaDon;
DROP TABLE IF EXISTS ChiTietDonHang;
DROP TABLE IF EXISTS DonHang;
DROP TABLE IF EXISTS ChiTietGioHang;
DROP TABLE IF EXISTS GioHang;
DROP TABLE IF EXISTS KhachHang;
DROP TABLE IF EXISTS MatHang;
DROP TABLE IF EXISTS NhaCungCap;
DROP TABLE IF EXISTS LoaiHang;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE LoaiHang (
    maLoaiHang  VARCHAR(20)  NOT NULL PRIMARY KEY,
    tenLoaiHang VARCHAR(100),
    moTa        VARCHAR(255)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE NhaCungCap (
    maNCC  VARCHAR(20)  NOT NULL PRIMARY KEY,
    tenNCC VARCHAR(100),
    sdt    VARCHAR(15),
    diaChi VARCHAR(255),
    email  VARCHAR(100)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE MatHang (
    maMatHang          VARCHAR(20)  NOT NULL PRIMARY KEY,
    tenMatHang         VARCHAR(100),
    moTa               VARCHAR(255),
    donViTinh          VARCHAR(20),
    giaBan             DOUBLE,
    giaNhap            DOUBLE,
    soLuongTon         INT,
    trangThai          VARCHAR(20),
    hinhAnh            VARCHAR(255),
    LoaiHangmaLoaiHang VARCHAR(20)  NOT NULL,
    NhaCungCapmaNCC    VARCHAR(20)  NOT NULL,
    FOREIGN KEY (LoaiHangmaLoaiHang) REFERENCES LoaiHang (maLoaiHang),
    FOREIGN KEY (NhaCungCapmaNCC) REFERENCES NhaCungCap (maNCC)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE KhachHang (
    maKhachHang VARCHAR(20)  NOT NULL PRIMARY KEY,
    hoTen       VARCHAR(100),
    email       VARCHAR(100),
    soDienThoai VARCHAR(15),
    diaChi      VARCHAR(255),
    matKhau     VARCHAR(255)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE GioHang (
    maGioHang            VARCHAR(20) NOT NULL PRIMARY KEY,
    ngayTao              DATE,
    KhachHangmaKhachHang VARCHAR(20) NOT NULL UNIQUE,
    FOREIGN KEY (KhachHangmaKhachHang) REFERENCES KhachHang (maKhachHang)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE ChiTietGioHang (
    GioHangmaGioHang VARCHAR(20) NOT NULL,
    MatHangmaMatHang VARCHAR(20) NOT NULL,
    soLuong          INT,
    donGia           DOUBLE,
    PRIMARY KEY (GioHangmaGioHang, MatHangmaMatHang),
    FOREIGN KEY (GioHangmaGioHang) REFERENCES GioHang (maGioHang),
    FOREIGN KEY (MatHangmaMatHang) REFERENCES MatHang (maMatHang)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE DonHang (
    maDonHang            VARCHAR(20) NOT NULL PRIMARY KEY,
    ngayDatHang          DATE,
    diaChiGiaoHang       VARCHAR(255),
    trangThai            VARCHAR(30),
    tongTien             DOUBLE,
    phuongThucTT         VARCHAR(30),
    KhachHangmaKhachHang VARCHAR(20) NOT NULL,
    FOREIGN KEY (KhachHangmaKhachHang) REFERENCES KhachHang (maKhachHang)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE ChiTietDonHang (
    DonHangmaDonHang VARCHAR(20) NOT NULL,
    MatHangmaMatHang VARCHAR(20) NOT NULL,
    soLuong          INT,
    donGia           DOUBLE,
    PRIMARY KEY (DonHangmaDonHang, MatHangmaMatHang),
    FOREIGN KEY (DonHangmaDonHang) REFERENCES DonHang (maDonHang),
    FOREIGN KEY (MatHangmaMatHang) REFERENCES MatHang (maMatHang)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE HoaDon (
    maHoaDon             VARCHAR(20) NOT NULL PRIMARY KEY,
    ngayLap              DATE,
    trangThai            VARCHAR(30),
    tongTien             DOUBLE,
    DonHangmaDonHang     VARCHAR(20) NOT NULL UNIQUE,
    KhachHangmaKhachHang VARCHAR(20) NOT NULL,
    FOREIGN KEY (DonHangmaDonHang) REFERENCES DonHang (maDonHang),
    FOREIGN KEY (KhachHangmaKhachHang) REFERENCES KhachHang (maKhachHang)
) DEFAULT CHARSET = utf8mb4;

CREATE TABLE ChiTietHoaDon (
    HoaDonmaHoaDon   VARCHAR(20) NOT NULL,
    MatHangmaMatHang VARCHAR(20) NOT NULL,
    soLuong          INT,
    donGia           DOUBLE,
    PRIMARY KEY (HoaDonmaHoaDon, MatHangmaMatHang),
    FOREIGN KEY (HoaDonmaHoaDon) REFERENCES HoaDon (maHoaDon),
    FOREIGN KEY (MatHangmaMatHang) REFERENCES MatHang (maMatHang)
) DEFAULT CHARSET = utf8mb4;
