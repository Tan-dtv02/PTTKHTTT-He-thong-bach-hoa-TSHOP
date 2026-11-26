package com.tshop.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/** Truy van thong ke doanh thu tren cac hoa don "Da thanh toan" */
@Repository
public class HoaDonModel {
    private final JdbcTemplate jdbc;

    public HoaDonModel(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Map<String, Object>> getDanhSachHoaDon(LocalDate tuNgay, LocalDate denNgay) {
        String sql = "SELECT h.maHoaDon AS maHoaDon, DATE_FORMAT(h.ngayLap, '%d/%m/%Y') AS ngayLap, "
                + "h.DonHangmaDonHang AS maDonHang, k.hoTen AS hoTen, "
                + "SUM(ct.soLuong) AS soLuong, SUM(ct.soLuong * ct.donGia) AS thanhTien "
                + "FROM HoaDon h "
                + "JOIN KhachHang k ON k.maKhachHang = h.KhachHangmaKhachHang "
                + "JOIN ChiTietHoaDon ct ON ct.HoaDonmaHoaDon = h.maHoaDon "
                + "WHERE h.trangThai = 'Đã thanh toán' AND h.ngayLap BETWEEN ? AND ? "
                + "GROUP BY h.maHoaDon, h.ngayLap, h.DonHangmaDonHang, k.hoTen "
                + "ORDER BY h.ngayLap, h.maHoaDon";
        return jdbc.queryForList(sql, tuNgay, denNgay);
    }

    public List<Map<String, Object>> getMatHangBanChay(LocalDate tuNgay, LocalDate denNgay) {
        String sql = "SELECT m.maMatHang AS maMatHang, m.tenMatHang AS tenMatHang, m.donViTinh AS donViTinh, "
                + "l.tenLoaiHang AS tenLoaiHang, SUM(ct.soLuong) AS soLuong, "
                + "SUM(ct.soLuong * ct.donGia) AS thanhTien "
                + "FROM ChiTietHoaDon ct "
                + "JOIN HoaDon h ON h.maHoaDon = ct.HoaDonmaHoaDon "
                + "JOIN MatHang m ON m.maMatHang = ct.MatHangmaMatHang "
                + "JOIN LoaiHang l ON l.maLoaiHang = m.LoaiHangmaLoaiHang "
                + "WHERE h.trangThai = 'Đã thanh toán' AND h.ngayLap BETWEEN ? AND ? "
                + "GROUP BY m.maMatHang, m.tenMatHang, m.donViTinh, l.tenLoaiHang "
                + "ORDER BY soLuong DESC, thanhTien DESC";
        return jdbc.queryForList(sql, tuNgay, denNgay);
    }

    public List<Map<String, Object>> getKhachMuaNhieu(LocalDate tuNgay, LocalDate denNgay) {
        String sql = "SELECT k.maKhachHang AS maKhachHang, k.hoTen AS hoTen, k.soDienThoai AS soDienThoai, "
                + "COUNT(DISTINCT h.maHoaDon) AS soHoaDon, SUM(ct.soLuong * ct.donGia) AS thanhTien "
                + "FROM HoaDon h "
                + "JOIN KhachHang k ON k.maKhachHang = h.KhachHangmaKhachHang "
                + "JOIN ChiTietHoaDon ct ON ct.HoaDonmaHoaDon = h.maHoaDon "
                + "WHERE h.trangThai = 'Đã thanh toán' AND h.ngayLap BETWEEN ? AND ? "
                + "GROUP BY k.maKhachHang, k.hoTen, k.soDienThoai "
                + "ORDER BY thanhTien DESC";
        return jdbc.queryForList(sql, tuNgay, denNgay);
    }
}
