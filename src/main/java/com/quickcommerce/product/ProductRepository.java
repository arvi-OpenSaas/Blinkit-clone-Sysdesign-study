package com.quickcommerce.product;

import com.quickcommerce.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByCategory(String Category, Pageable pageable);

    Page<Product> findByIsActivetrue(Pageable pageable);

    Page<Product> findByCategoryandIsActiveTrue(String Category, Pageable pageable);
}
