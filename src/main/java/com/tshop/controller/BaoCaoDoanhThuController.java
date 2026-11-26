package com.tshop.controller;

import com.tshop.dao.HoaDonModel;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class BaoCaoDoanhThuController {
    private final HoaDonModel hoaDonModel;
    private List<Map<String, Object>> dsHoaDon;

    public BaoCaoDoanhThuController(HoaDonModel hoaDonModel) {
        this.hoaDonModel = hoaDonModel;
    }

    @GetMapping("/quan-ly/bao-cao")
    public String thongKeDoanhThu(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tuNgay,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate denNgay,
            @RequestParam(defaultValue = "tat-ca") String kieuLoc,
            @RequestParam(required = false) String xem,
            Model model) {
        model.addAttribute("kieuLoc", kieuLoc);
        if (xem == null) {
            // Lan dau mo: chi hien form loc voi khoang thoi gian mac dinh
            model.addAttribute("tuNgay", LocalDate.now().withDayOfMonth(1).minusMonths(2));
            model.addAttribute("denNgay", LocalDate.now());
            return "admin/bao-cao";
        }
        model.addAttribute("tuNgay", tuNgay);
        model.addAttribute("denNgay", denNgay);
        if (!kiemTraKhoangThoiGian(tuNgay, denNgay)) {
            model.addAttribute("loi", "Khoảng thời gian không hợp lệ, ngày bắt đầu phải nhỏ hơn hoặc bằng ngày kết thúc.");
            return "admin/bao-cao";
        }
        dsHoaDon = hoaDonModel.getDanhSachHoaDon(tuNgay, denNgay);
        double tong = tinhTongDoanhThu(dsHoaDon);
        long soLuong = 0;
        for (Map<String, Object> r : dsHoaDon) {
            soLuong += ((Number) r.get("soLuong")).longValue();
        }
        model.addAttribute("daXem", true);
        model.addAttribute("tongDoanhThu", tong);
        model.addAttribute("soHoaDon", dsHoaDon.size());
        model.addAttribute("tongSoLuong", soLuong);
        if (dsHoaDon.isEmpty()) {
            model.addAttribute("rong", true);
            return "admin/bao-cao";
        }
        switch (kieuLoc) {
            case "ban-chay" -> model.addAttribute("dsKetQua", xemBaoCaoMatHangBanChay(tuNgay, denNgay));
            case "khach-mua-nhieu" -> model.addAttribute("dsKetQua", xemBaoCaoKhachMuaNhieu(tuNgay, denNgay));
            default -> model.addAttribute("dsKetQua", dsHoaDon);
        }
        return "admin/bao-cao";
    }

    public List<Map<String, Object>> xemBaoCaoMatHangBanChay(LocalDate tuNgay, LocalDate denNgay) {
        return hoaDonModel.getMatHangBanChay(tuNgay, denNgay);
    }

    public List<Map<String, Object>> xemBaoCaoKhachMuaNhieu(LocalDate tuNgay, LocalDate denNgay) {
        return hoaDonModel.getKhachMuaNhieu(tuNgay, denNgay);
    }

    public boolean kiemTraKhoangThoiGian(LocalDate tuNgay, LocalDate denNgay) {
        return tuNgay != null && denNgay != null && !tuNgay.isAfter(denNgay);
    }

    public double tinhTongDoanhThu(List<Map<String, Object>> ds) {
        double tong = 0;
        for (Map<String, Object> r : ds) {
            tong += ((Number) r.get("thanhTien")).doubleValue();
        }
        return tong;
    }
}
