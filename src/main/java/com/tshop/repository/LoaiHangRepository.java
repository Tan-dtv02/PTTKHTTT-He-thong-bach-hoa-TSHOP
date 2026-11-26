package com.tshop.repository;

import com.tshop.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LoaiHangRepository extends JpaRepository<LoaiHang, String> {
    List<LoaiHang> findAllByOrderByMaLoaiHangAsc();
}
