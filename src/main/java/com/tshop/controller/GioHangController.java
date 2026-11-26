package com.tshop.controller;

import com.tshop.config.PhienDangNhap;
import com.tshop.model.ChiTietGioHang;
import com.tshop.model.ChiTietGioHangId;
import com.tshop.model.GioHang;
import com.tshop.model.MatHang;
import com.tshop.repository.ChiTietGioHangRepository;
import com.tshop.repository.GioHangRepository;
import com.tshop.repository.MatHangRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class GioHangController {
    private final GioHangRepository gioHangRepository;
    private final ChiTietGioHangRepository chiTietGioHangRepository;
    private final MatHangRepository matHangRepository;
    private GioHang gioHang;

    public GioHangController(GioHangRepository gioHangRepository, ChiTietGioHangRepository chiTietGioHangRepository,
                             MatHangRepository matHangRepository) {
        this.gioHangRepository = gioHangRepository;
        this.chiTietGioHangRepository = chiTietGioHangRepository;
        this.matHangRepository = matHangRepository;
    }

    @GetMapping("/gio-hang")
    public String xemGioHang(HttpSession session, Model model) {
        gioHang = layGioHang(session);
        List<ChiTietGioHang> ds = chiTietGioHangRepository.findByGioHang_MaGioHang(gioHang.getMaGioHang());
        double tong = 0;
        for (ChiTietGioHang ct : ds) {
            tong += ct.tinhThanhTien();
        }
        model.addAttribute("dsChiTiet", ds);
        model.addAttribute("tongTien", tong);
        return "gio-hang";
    }

    @PostMapping("/gio-hang/them")
    public String themVaoGio(@RequestParam String maMatHang, @RequestParam(defaultValue = "1") int soLuong,
                             HttpSession session, RedirectAttributes ra) {
        gioHang = layGioHang(session);
        MatHang mh = matHangRepository.findById(maMatHang).orElse(null);
        if (mh == null || !MatHang.CON_HANG.equals(mh.getTrangThai())) {
            ra.addFlashAttribute("loi", "Mặt hàng hiện không thể đặt mua.");
            return "redirect:/gio-hang";
        }
        ChiTietGioHangId id = new ChiTietGioHangId(gioHang.getMaGioHang(), maMatHang);
        ChiTietGioHang ct = chiTietGioHangRepository.findById(id).orElse(null);
        if (ct == null) {
            ct = new ChiTietGioHang(0, mh.getGiaBan());
            ct.setId(id);
            ct.setGioHang(gioHang);
            ct.setMatHang(mh);
        }
        ct.setSoLuong(ct.getSoLuong() + Math.max(1, soLuong));
        chiTietGioHangRepository.save(ct);
        ra.addFlashAttribute("thongBao", "Đã thêm \"" + mh.getTenMatHang() + "\" vào giỏ hàng.");
        return "redirect:/gio-hang";
    }

    @PostMapping("/gio-hang/cap-nhat")
    public String capNhatSoLuong(@RequestParam String maMatHang, @RequestParam int soLuong, HttpSession session) {
        gioHang = layGioHang(session);
        ChiTietGioHangId id = new ChiTietGioHangId(gioHang.getMaGioHang(), maMatHang);
        chiTietGioHangRepository.findById(id).ifPresent(ct -> {
            if (soLuong <= 0) {
                chiTietGioHangRepository.delete(ct);
            } else {
                ct.setSoLuong(soLuong);
                chiTietGioHangRepository.save(ct);
            }
        });
        return "redirect:/gio-hang";
    }

    @PostMapping("/gio-hang/xoa")
    public String xoaKhoiGio(@RequestParam String maMatHang, HttpSession session) {
        gioHang = layGioHang(session);
        chiTietGioHangRepository.findById(new ChiTietGioHangId(gioHang.getMaGioHang(), maMatHang))
                .ifPresent(chiTietGioHangRepository::delete);
        return "redirect:/gio-hang";
    }

    private GioHang layGioHang(HttpSession session) {
        String maKH = (String) session.getAttribute(PhienDangNhap.MA_KHACH_HANG);
        return gioHangRepository.findByKhachHang_MaKhachHang(maKH).orElseThrow();
    }
}
