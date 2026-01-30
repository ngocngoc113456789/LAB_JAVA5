package com.example.LAB6.dao;
import com.example.LAB6.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductDAO extends JpaRepository<Product, Integer> {
    // Tìm sản phẩm theo khoảng giá (Ví dụ mở rộng cho bài 5)
    List<Product> findByPriceBetween(double min, double max);

    // Tìm theo tên
    Page<Product> findAllByNameLike(String keywords, Pageable pageable);
}