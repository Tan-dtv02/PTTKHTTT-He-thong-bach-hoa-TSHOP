package com.tshop.repository;

import com.tshop.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface GioHangRepository extends JpaRepository<GioHang, String> {
    Optional<GioHang> findByKhachHang_MaKhachHang(String maKhachHang);
}
