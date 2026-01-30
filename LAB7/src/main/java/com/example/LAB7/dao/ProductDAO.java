package com.example.LAB7.dao;

import com.example.LAB7.entity.Product;
import com.example.LAB7.model.Report;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductDAO extends JpaRepository<Product, Integer> {

    // --- BÀI 1: JPQL ---
    @Query("FROM Product o WHERE o.price BETWEEN ?1 AND ?2")
    List<Product> findByPrice(double minPrice, double maxPrice);

    // --- BÀI 4: DSL (Thay thế Bài 1) ---
    List<Product> findByPriceBetween(double minPrice, double maxPrice);

    // --- BÀI 2: JPQL ---
    @Query("FROM Product o WHERE o.name LIKE ?1")
    Page<Product> findByKeywords(String keywords, Pageable pageable);

    // --- BÀI 5: DSL (Thay thế Bài 2) ---
    Page<Product> findAllByNameLike(String keywords, Pageable pageable);

    // --- BÀI 3: Thống kê ---
    @Query("SELECT o.category AS group, sum(o.price) AS sum, count(o) AS count " +
            "FROM Product o " +
            "GROUP BY o.category " +
            "ORDER BY sum(o.price) DESC")
    List<Report> getInventoryByCategory();
}