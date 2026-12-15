package com.quickcommerce.product;

import com.quickcommerce.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Slice<Product> findByCategory(String Category, Pageable pageable);

    Slice<Product> findByIsActivetrue(Pageable pageable);

    Slice<Product> findByCategoryandIsActiveTrue(String Category, Pageable pageable);
}
