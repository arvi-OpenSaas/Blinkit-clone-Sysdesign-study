package com.quickcommerce.product.repository;

import com.quickcommerce.product.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Slice<Product> findByCategory(String Category, Pageable pageable);

    Slice<Product> findByIsActiveTrue(Pageable pageable);

    Slice<Product> findByIsActiveTrueAndProductIdGreaterThan(Long cursor,Pageable pageable);

    Slice<Product> findByCategoryAndIsActiveTrue(String Category, Pageable pageable);

    Optional<Product> findByIsActiveTrueAndProductId(Long productId);}
