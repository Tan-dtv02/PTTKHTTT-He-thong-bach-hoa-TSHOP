package com.tshop.controller;

import com.tshop.config.WebConfig;
import com.tshop.dto.MatHangForm;
import com.tshop.model.LoaiHang;
import com.tshop.model.MatHang;
import com.tshop.repository.LoaiHangRepository;
import com.tshop.repository.MatHangRepository;
import com.tshop.repository.NhaCungCapRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ThemMatHangController {
    private final MatHangRepository matHangRepository;
    private final LoaiHangRepository loaiHangRepository;
    private final NhaCungCapRepository nhaCungCapRepository;
    private List<LoaiHang> dsLoaiHang;

    public ThemMatHangController(MatHangRepository matHangRepository, LoaiHangRepository loaiHangRepository,
                                 NhaCungCapRepository nhaCungCapRepository) {
        this.matHangRepository = matHangRepository;
        this.loaiHangRepository = loaiHangRepository;
        this.nhaCungCapRepository = nhaCungCapRepository;
    }

    @GetMapping("/quan-ly/mat-hang/them")
    public String hienThiForm(Model model) {
        model.addAttribute("form", new MatHangForm());
        napDanhMuc(model);
        return "admin/them-mat-hang";
    }

    @PostMapping("/quan-ly/mat-hang/them")
    public String themMatHang(@ModelAttribute("form") MatHangForm form, BindingResult br,
                              @RequestParam(value = "fileAnh", required = false) MultipartFile fileAnh,
                              Model model, RedirectAttributes ra) {
        Map<String, String> loi = kiemTraHopLeDuLieu(form, br, fileAnh);
        if (!loi.isEmpty()) {
            model.addAttribute("loi", loi);
            napDanhMuc(model);
            return "admin/them-mat-hang";
        }
        String ma = sinhMaMatHang();
        String duongDan;
        try {
            duongDan = luuTepHinhAnh(fileAnh, ma);
        } catch (IOException e) {
            model.addAttribute("loiChung", "Thêm hàng hóa thất bại, vui lòng thử lại sau.");
            napDanhMuc(model);
            return "admin/them-mat-hang";
        }
        int ton = form.getSoLuongTon();
        MatHang mh = new MatHang(ma, form.getTenMatHang().trim(), form.getMoTa(), form.getDonViTinh().trim(),
                form.getGiaBan(), form.getGiaNhap() == null ? 0 : form.getGiaNhap(), ton, duongDan,
                ton > 0 ? MatHang.CON_HANG : MatHang.HET_HANG);
        mh.setLoaiHang(loaiHangRepository.findById(form.getMaLoaiHang()).orElseThrow());
        mh.setNhaCungCap(nhaCungCapRepository.findById(form.getMaNCC()).orElseThrow());
        matHangRepository.save(mh);
        ra.addFlashAttribute("thongBao", "Thêm hàng hóa thành công: " + ma + " - " + mh.getTenMatHang());
        ra.addFlashAttribute("maMoi", ma);
        return "redirect:/quan-ly/mat-hang";
    }

    /** Tra ve danh sach loi theo tung truong (rong = hop le) */
    public Map<String, String> kiemTraHopLeDuLieu(MatHangForm f, BindingResult br, MultipartFile fileAnh) {
        Map<String, String> loi = new LinkedHashMap<>();
        if (f.getTenMatHang() == null || f.getTenMatHang().isBlank()) {
            loi.put("tenMatHang", "Vui lòng nhập tên mặt hàng.");
        } else if (matHangRepository.existsByTenMatHangIgnoreCase(f.getTenMatHang().trim())) {
            loi.put("tenMatHang", "Tên mặt hàng đã tồn tại trong hệ thống.");
        }
        if (f.getMaLoaiHang() == null || f.getMaLoaiHang().isBlank()) {
            loi.put("maLoaiHang", "Vui lòng chọn loại hàng.");
        }
        if (f.getMaNCC() == null || f.getMaNCC().isBlank()) {
            loi.put("maNCC", "Vui lòng chọn nhà cung cấp.");
        }
        if (f.getDonViTinh() == null || f.getDonViTinh().isBlank()) {
            loi.put("donViTinh", "Vui lòng nhập đơn vị tính.");
        }
        if (br.hasFieldErrors("giaBan") || f.getGiaBan() == null || f.getGiaBan() <= 0) {
            loi.put("giaBan", "Giá bán phải là số lớn hơn 0.");
        }
        if (br.hasFieldErrors("giaNhap") || (f.getGiaNhap() != null && f.getGiaNhap() < 0)) {
            loi.put("giaNhap", "Giá nhập không hợp lệ.");
        }
        if (br.hasFieldErrors("soLuongTon") || f.getSoLuongTon() == null || f.getSoLuongTon() < 0) {
            loi.put("soLuongTon", "Số lượng tồn kho phải là số nguyên ≥ 0.");
        }
        if (fileAnh == null || fileAnh.isEmpty()) {
            loi.put("fileAnh", "Vui lòng chọn hình ảnh sản phẩm.");
        } else {
            String ct = fileAnh.getContentType();
            if (ct == null || !(ct.equals("image/jpeg") || ct.equals("image/png") || ct.equals("image/webp"))) {
                loi.put("fileAnh", "Chỉ chấp nhận ảnh định dạng JPG, PNG hoặc WEBP.");
            } else if (fileAnh.getSize() > 2 * 1024 * 1024) {
                loi.put("fileAnh", "Dung lượng ảnh tối đa 2MB.");
            }
        }
        return loi;
    }

    public String luuTepHinhAnh(MultipartFile fileAnh, String maMatHang) throws IOException {
        String ten = fileAnh.getOriginalFilename() == null ? "" : fileAnh.getOriginalFilename();
        String duoi = ten.contains(".") ? ten.substring(ten.lastIndexOf('.')).toLowerCase() : ".png";
        Path thuMuc = Paths.get(WebConfig.THU_MUC_ANH);
        Files.createDirectories(thuMuc);
        Files.copy(fileAnh.getInputStream(), thuMuc.resolve(maMatHang + duoi), StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + maMatHang + duoi;
    }

    private void napDanhMuc(Model model) {
        dsLoaiHang = loaiHangRepository.findAllByOrderByMaLoaiHangAsc();
        model.addAttribute("dsLoaiHang", dsLoaiHang);
        model.addAttribute("dsNCC", nhaCungCapRepository.findAllByOrderByMaNCCAsc());
    }

    private String sinhMaMatHang() {
        int max = 0;
        for (MatHang m : matHangRepository.findAll()) {
            try {
                max = Math.max(max, Integer.parseInt(m.getMaMatHang().substring(2)));
            } catch (NumberFormatException ignored) {
                // bo qua ma khong dung dinh dang
            }
        }
        return String.format("MH%03d", max + 1);
    }
}
