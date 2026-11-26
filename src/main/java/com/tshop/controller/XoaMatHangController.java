package com.tshop.controller;

import com.tshop.config.WebConfig;
import com.tshop.dao.MatHangDAO;
import com.tshop.model.MatHang;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class XoaMatHangController {
    private final MatHangDAO matHangDAO;

    public XoaMatHangController(MatHangDAO matHangDAO) {
        this.matHangDAO = matHangDAO;
    }

    /** Danh sach quan ly hang hoa (dung chung cho Them va Xoa) */
    @GetMapping("/quan-ly/mat-hang")
    public String hienThiDanhSach(@RequestParam(required = false) String tuKhoa, Model model) {
        List<MatHang> ds = matHangDAO.layDanhSachDangBan();
        if (tuKhoa != null && !tuKhoa.isBlank()) {
            String k = TimKiemMatHangController.boDau(tuKhoa.trim());
            ds = ds.stream().filter(m -> TimKiemMatHangController.boDau(m.getTenMatHang()).contains(k)
                    || m.getMaMatHang().toLowerCase().contains(k)).collect(Collectors.toList());
            model.addAttribute("tuKhoa", tuKhoa.trim());
        }
        model.addAttribute("dsMatHang", ds);
        return "admin/mat-hang";
    }

    public MatHang timMatHang(String maMH) {
        return matHangDAO.timMatHangTheoMa(maMH);
    }

    /** true neu duoc phep xoa (khong nam trong don hang chua hoan tat) */
    public boolean kiemTraDieuKienXoa(String maMH) {
        return matHangDAO.demDonHangChuaHoanTat(maMH) == 0;
    }

    @PostMapping("/quan-ly/mat-hang/xoa")
    public String xoaMatHang(@RequestParam String maMH, RedirectAttributes ra) {
        MatHang mh = timMatHang(maMH);
        if (mh == null) {
            ra.addFlashAttribute("loi", "Không tìm thấy mặt hàng " + maMH + ".");
            return "redirect:/quan-ly/mat-hang";
        }
        try {
            if (!kiemTraDieuKienXoa(maMH)) {
                ra.addFlashAttribute("loi", "Không thể xóa mặt hàng \"" + mh.getTenMatHang()
                        + "\" vì đang có đơn hàng chưa xử lý xong.");
                return "redirect:/quan-ly/mat-hang";
            }
            if (matHangDAO.demHoaDonGiaoDich(maMH) > 0) {
                // Da phat sinh giao dich: chuyen sang Ngung kinh doanh de bao toan lich su
                matHangDAO.ngungKinhDoanh(maMH);
            } else {
                // Chua phat sinh giao dich: xoa cung ban ghi va tep anh
                matHangDAO.xoaVinhVien(maMH);
                if (mh.getHinhAnh() != null && mh.getHinhAnh().startsWith("/uploads/")) {
                    Files.deleteIfExists(Paths.get(WebConfig.THU_MUC_ANH, mh.getHinhAnh().substring(9)));
                }
            }
            ra.addFlashAttribute("thongBao", "Xóa hàng hóa thành công: " + maMH + " - " + mh.getTenMatHang());
        } catch (Exception e) {
            ra.addFlashAttribute("loi", "Xóa hàng hóa thất bại, vui lòng thử lại sau.");
        }
        return "redirect:/quan-ly/mat-hang";
    }
}
