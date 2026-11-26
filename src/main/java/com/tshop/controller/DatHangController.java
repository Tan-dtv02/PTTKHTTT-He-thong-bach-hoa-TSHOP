package com.tshop.controller;

import com.tshop.config.PhienDangNhap;
import com.tshop.model.*;
import com.tshop.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class DatHangController {
    private final GioHangRepository gioHangRepository;
    private final ChiTietGioHangRepository chiTietGioHangRepository;
    private final DonHangRepository donHangRepository;
    private final ChiTietDonHangRepository chiTietDonHangRepository;
    private final KhachHangRepository khachHangRepository;
    private DonHang donHang;

    public DatHangController(GioHangRepository gioHangRepository, ChiTietGioHangRepository chiTietGioHangRepository,
                             DonHangRepository donHangRepository, ChiTietDonHangRepository chiTietDonHangRepository,
                             KhachHangRepository khachHangRepository) {
        this.gioHangRepository = gioHangRepository;
        this.chiTietGioHangRepository = chiTietGioHangRepository;
        this.donHangRepository = donHangRepository;
        this.chiTietDonHangRepository = chiTietDonHangRepository;
        this.khachHangRepository = khachHangRepository;
    }

    @GetMapping("/dat-hang")
    public String hienThiTrangThanhToan(HttpSession session, Model model) {
        String maKH = (String) session.getAttribute(PhienDangNhap.MA_KHACH_HANG);
        GioHang gh = gioHangRepository.findByKhachHang_MaKhachHang(maKH).orElseThrow();
        List<ChiTietGioHang> ds = chiTietGioHangRepository.findByGioHang_MaGioHang(gh.getMaGioHang());
        if (ds.isEmpty()) {
            return "redirect:/gio-hang";
        }
        KhachHang kh = khachHangRepository.findById(maKH).orElseThrow();
        napDuLieuForm(model, kh, ds, kh.getDiaChi());
        return "dat-hang";
    }

    @PostMapping("/dat-hang")
    @Transactional
    public String xacNhanDatHang(@RequestParam String diaChi, @RequestParam String phuongThucTT,
                                 HttpSession session, Model model) {
        String maKH = (String) session.getAttribute(PhienDangNhap.MA_KHACH_HANG);
        KhachHang kh = khachHangRepository.findById(maKH).orElseThrow();
        GioHang gh = gioHangRepository.findByKhachHang_MaKhachHang(maKH).orElseThrow();
        List<ChiTietGioHang> ds = chiTietGioHangRepository.findByGioHang_MaGioHang(gh.getMaGioHang());
        if (ds.isEmpty()) {
            return "redirect:/gio-hang";
        }
        if (!kiemTraThongTinGiaoHang(diaChi)) {
            model.addAttribute("loi", "Vui lòng nhập địa chỉ giao hàng (tối thiểu 10 ký tự).");
            napDuLieuForm(model, kh, ds, diaChi);
            return "dat-hang";
        }
        // Kiem tra ton kho lan cuoi truoc khi chot don
        for (ChiTietGioHang ct : ds) {
            MatHang mh = ct.getMatHang();
            if (!MatHang.CON_HANG.equals(mh.getTrangThai()) || !mh.kiemTraTonKho(ct.getSoLuong())) {
                model.addAttribute("loi", "Mặt hàng \"" + mh.getTenMatHang()
                        + "\" không đủ số lượng tồn kho để đáp ứng đơn hàng (còn " + mh.getSoLuongTon()
                        + " " + mh.getDonViTinh().toLowerCase() + "). Vui lòng cập nhật lại giỏ hàng.");
                napDuLieuForm(model, kh, ds, diaChi);
                return "dat-hang";
            }
        }
        // Tao don hang, chi tiet don hang, tru ton kho, lam trong gio
        donHang = new DonHang(sinhMaDonHang(), LocalDate.now(), diaChi.trim(), DonHang.CHO_XAC_NHAN, 0, phuongThucTT);
        donHang.setKhachHang(kh);
        double tong = 0;
        for (ChiTietGioHang ct : ds) {
            tong += ct.getSoLuong() * ct.getMatHang().getGiaBan();
        }
        donHang.setTongTien(tong);
        donHangRepository.save(donHang);
        for (ChiTietGioHang ct : ds) {
            MatHang mh = ct.getMatHang();
            ChiTietDonHang ctdh = new ChiTietDonHang(ct.getSoLuong(), mh.getGiaBan());
            ctdh.setId(new ChiTietDonHangId(donHang.getMaDonHang(), mh.getMaMatHang()));
            ctdh.setDonHang(donHangRepository.getReferenceById(donHang.getMaDonHang()));
            ctdh.setMatHang(mh);
            chiTietDonHangRepository.save(ctdh);
            mh.capNhatSoLuongTon(ct.getSoLuong());
        }
        chiTietGioHangRepository.deleteAll(ds);
        return "redirect:/dat-hang/thanh-cong/" + donHang.getMaDonHang();
    }

    @GetMapping("/dat-hang/thanh-cong/{maDonHang}")
    public String hienThiXacNhanDonHang(@PathVariable String maDonHang, Model model) {
        DonHang dh = donHangRepository.findById(maDonHang).orElseThrow();
        model.addAttribute("donHang", dh);
        model.addAttribute("dsChiTiet", chiTietDonHangRepository.findByDonHang_MaDonHang(maDonHang));
        return "dat-hang-thanh-cong";
    }

    public boolean kiemTraThongTinGiaoHang(String diaChi) {
        return diaChi != null && diaChi.trim().length() >= 10;
    }

    private void napDuLieuForm(Model model, KhachHang kh, List<ChiTietGioHang> ds, String diaChi) {
        double tong = 0;
        for (ChiTietGioHang ct : ds) {
            tong += ct.tinhThanhTien();
        }
        model.addAttribute("kh", kh);
        model.addAttribute("dsChiTiet", ds);
        model.addAttribute("tongTien", tong);
        model.addAttribute("diaChi", diaChi);
    }

    private String sinhMaDonHang() {
        long n = donHangRepository.count() + 1;
        String ma = String.format("DH%03d", n);
        while (donHangRepository.existsById(ma)) {
            n++;
            ma = String.format("DH%03d", n);
        }
        return ma;
    }
}
