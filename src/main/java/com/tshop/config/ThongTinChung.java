package com.tshop.config;

import com.tshop.repository.ChiTietGioHangRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Dua so luong mat hang trong gio vao moi trang (hien o thanh dieu huong) */
@ControllerAdvice
public class ThongTinChung {
    private final ChiTietGioHangRepository chiTietGioHangRepository;

    public ThongTinChung(ChiTietGioHangRepository chiTietGioHangRepository) {
        this.chiTietGioHangRepository = chiTietGioHangRepository;
    }

    @ModelAttribute("tenKhachHang")
    public Object tenKhachHang(HttpSession session) {
        return session.getAttribute(PhienDangNhap.TEN_KHACH_HANG);
    }

    @ModelAttribute("tenQuanLy")
    public Object tenQuanLy(HttpSession session) {
        return session.getAttribute(PhienDangNhap.QUAN_LY);
    }

    @ModelAttribute("soMonTrongGio")
    public int soMonTrongGio(HttpSession session) {
        Object ma = session.getAttribute(PhienDangNhap.MA_KHACH_HANG);
        if (ma == null) {
            return 0;
        }
        return chiTietGioHangRepository.findByGioHang_MaGioHang("GH" + ma.toString().substring(2)).size();
    }
}
