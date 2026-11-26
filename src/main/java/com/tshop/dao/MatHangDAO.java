package com.tshop.dao;

import com.tshop.model.MatHang;
import com.tshop.repository.MatHangRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Lop truy cap du lieu mat hang dung cho chuc nang Xoa mat hang */
@Repository
public class MatHangDAO {
    private final JdbcTemplate jdbc;
    private final MatHangRepository matHangRepository;

    public MatHangDAO(JdbcTemplate jdbc, MatHangRepository matHangRepository) {
        this.jdbc = jdbc;
        this.matHangRepository = matHangRepository;
    }

    public List<MatHang> layDanhSachDangBan() {
        return matHangRepository.findByTrangThaiNotOrderByMaMatHangAsc(MatHang.NGUNG_KINH_DOANH);
    }

    public MatHang timMatHangTheoMa(String maMH) {
        return matHangRepository.findById(maMH).orElse(null);
    }

    /** So don hang chua hoan tat (Cho xac nhan, Da xac nhan, Dang giao) co chua mat hang */
    public int demDonHangChuaHoanTat(String maMH) {
        String sql = "SELECT COUNT(*) FROM ChiTietDonHang ct "
                + "JOIN DonHang d ON d.maDonHang = ct.DonHangmaDonHang "
                + "WHERE ct.MatHangmaMatHang = ? "
                + "AND d.trangThai IN ('Chờ xác nhận', 'Đã xác nhận', 'Đang giao')";
        Integer n = jdbc.queryForObject(sql, Integer.class, maMH);
        return n == null ? 0 : n;
    }

    /** So giao dich da phat sinh (chi tiet don hang + chi tiet hoa don) */
    public int demHoaDonGiaoDich(String maMH) {
        Integer a = jdbc.queryForObject(
                "SELECT COUNT(*) FROM ChiTietHoaDon WHERE MatHangmaMatHang = ?", Integer.class, maMH);
        Integer b = jdbc.queryForObject(
                "SELECT COUNT(*) FROM ChiTietDonHang WHERE MatHangmaMatHang = ?", Integer.class, maMH);
        return (a == null ? 0 : a) + (b == null ? 0 : b);
    }

    public boolean ngungKinhDoanh(String maMH) {
        return jdbc.update("UPDATE MatHang SET trangThai = ? WHERE maMatHang = ?",
                MatHang.NGUNG_KINH_DOANH, maMH) > 0;
    }

    public boolean xoaVinhVien(String maMH) {
        jdbc.update("DELETE FROM ChiTietGioHang WHERE MatHangmaMatHang = ?", maMH);
        return jdbc.update("DELETE FROM MatHang WHERE maMatHang = ?", maMH) > 0;
    }
}
