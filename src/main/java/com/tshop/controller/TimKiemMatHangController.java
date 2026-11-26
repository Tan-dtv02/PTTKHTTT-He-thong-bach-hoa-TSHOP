package com.tshop.controller;

import com.tshop.model.LoaiHang;
import com.tshop.model.MatHang;
import com.tshop.repository.LoaiHangRepository;
import com.tshop.repository.MatHangRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.Normalizer;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class TimKiemMatHangController {
    private final MatHangRepository matHangRepository;
    private final LoaiHangRepository loaiHangRepository;
    private List<MatHang> dsMatHang;

    public TimKiemMatHangController(MatHangRepository matHangRepository, LoaiHangRepository loaiHangRepository) {
        this.matHangRepository = matHangRepository;
        this.loaiHangRepository = loaiHangRepository;
    }

    /** Tim kiem mat hang theo ten (hoac ten loai hang); tu khoa rong thi hien tat ca */
    @GetMapping("/")
    public String timKiemTheoTen(@RequestParam(required = false) String tuKhoa, Model model) {
        List<MatHang> tatCa = matHangRepository.findByTrangThaiNotOrderByMaMatHangAsc(MatHang.NGUNG_KINH_DOANH);
        if (tuKhoa == null || tuKhoa.isBlank()) {
            dsMatHang = tatCa;
            model.addAttribute("tieuDe", "Tất cả mặt hàng");
        } else {
            String k = boDau(tuKhoa.trim());
            dsMatHang = tatCa.stream()
                    .filter(m -> boDau(m.getTenMatHang()).contains(k)
                            || boDau(m.getLoaiHang().getTenLoaiHang()).contains(k))
                    .collect(Collectors.toList());
            model.addAttribute("tieuDe", "Kết quả tìm kiếm cho \"" + tuKhoa.trim() + "\"");
            model.addAttribute("tuKhoa", tuKhoa.trim());
        }
        return hienThi(model, tatCa);
    }

    @GetMapping("/loai/{maLoaiHang}")
    public String locTheoLoaiHang(@PathVariable String maLoaiHang, Model model) {
        List<MatHang> tatCa = matHangRepository.findByTrangThaiNotOrderByMaMatHangAsc(MatHang.NGUNG_KINH_DOANH);
        dsMatHang = tatCa.stream()
                .filter(m -> m.getLoaiHang().getMaLoaiHang().equals(maLoaiHang))
                .collect(Collectors.toList());
        LoaiHang lh = loaiHangRepository.findById(maLoaiHang).orElse(null);
        model.addAttribute("tieuDe", lh == null ? "Loại hàng" : lh.getTenLoaiHang());
        model.addAttribute("maLoaiHangChon", maLoaiHang);
        return hienThi(model, tatCa);
    }

    @GetMapping("/mat-hang/{maMatHang}")
    public String xemChiTiet(@PathVariable String maMatHang, Model model) {
        MatHang mh = matHangRepository.findById(maMatHang).orElse(null);
        if (mh == null) {
            return "redirect:/";
        }
        model.addAttribute("mh", mh);
        model.addAttribute("dsLoaiHang", loaiHangRepository.findAllByOrderByMaLoaiHangAsc());
        return "chi-tiet";
    }

    private String hienThi(Model model, List<MatHang> tatCa) {
        model.addAttribute("dsLoaiHang", loaiHangRepository.findAllByOrderByMaLoaiHangAsc());
        model.addAttribute("dsMatHang", dsMatHang);
        if (dsMatHang.isEmpty()) {
            // Goi y mot so mat hang noi bat
            model.addAttribute("dsGoiY", tatCa.stream()
                    .filter(m -> MatHang.CON_HANG.equals(m.getTrangThai())).limit(4).collect(Collectors.toList()));
        }
        return "index";
    }

    static String boDau(String s) {
        String t = Normalizer.normalize(s.toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return t.replace('đ', 'd');
    }
}
