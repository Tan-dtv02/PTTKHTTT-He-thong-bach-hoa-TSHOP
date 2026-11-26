package com.tshop.controller;

import com.tshop.config.PhienDangNhap;
import com.tshop.model.KhachHang;
import com.tshop.repository.KhachHangRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DangNhapController {
    private final KhachHangRepository khachHangRepository;

    public DangNhapController(KhachHangRepository khachHangRepository) {
        this.khachHangRepository = khachHangRepository;
    }

    @GetMapping("/dang-nhap")
    public String hienThiDangNhap(@RequestParam(required = false) String can, Model model) {
        if ("khach".equals(can)) {
            model.addAttribute("thongBao", "Vui lòng đăng nhập tài khoản khách hàng để tiếp tục.");
        } else if ("quanly".equals(can)) {
            model.addAttribute("thongBao", "Vui lòng đăng nhập tài khoản nhân viên quản lý.");
        }
        return "dang-nhap";
    }

    @PostMapping("/dang-nhap")
    public String dangNhap(@RequestParam String tenDangNhap, @RequestParam String matKhau,
                           HttpSession session, Model model) {
        session.invalidate();
        if (PhienDangNhap.TK_QUAN_LY.equals(tenDangNhap.trim()) && PhienDangNhap.MK_QUAN_LY.equals(matKhau)) {
            HttpSessionHolder.moi().setAttribute(PhienDangNhap.QUAN_LY, PhienDangNhap.TEN_QUAN_LY);
            return "redirect:/quan-ly/mat-hang";
        }
        KhachHang kh = khachHangRepository.findByEmailIgnoreCase(tenDangNhap.trim()).orElse(null);
        if (kh != null && kh.xacThucDangNhap(matKhau)) {
            HttpSession s = HttpSessionHolder.moi();
            s.setAttribute(PhienDangNhap.MA_KHACH_HANG, kh.getMaKhachHang());
            s.setAttribute(PhienDangNhap.TEN_KHACH_HANG, kh.getHoTen());
            return "redirect:/";
        }
        model.addAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng. Vui lòng nhập lại.");
        model.addAttribute("tenDangNhap", tenDangNhap);
        return "dang-nhap";
    }

    @GetMapping("/dang-xuat")
    public String dangXuat(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
