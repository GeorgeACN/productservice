package com.quickshop.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quickshop.productservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}