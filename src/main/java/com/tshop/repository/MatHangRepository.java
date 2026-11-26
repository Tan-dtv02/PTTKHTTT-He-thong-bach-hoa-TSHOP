package com.tshop.repository;

import com.tshop.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MatHangRepository extends JpaRepository<MatHang, String> {
    List<MatHang> findByTrangThaiNotOrderByMaMatHangAsc(String trangThai);

    boolean existsByTenMatHangIgnoreCase(String tenMatHang);
}
