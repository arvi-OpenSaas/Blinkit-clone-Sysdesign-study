package com.quickcommerce.product.service;

import com.quickcommerce.common.dto.CursorPaginatedResponse;
import com.quickcommerce.common.dto.PaginatedResponse;
import com.quickcommerce.common.exception.InvalidCursorPaginationException;
import com.quickcommerce.common.exception.InvalidPaginationException;
import com.quickcommerce.product.dto.CreateProductRequest;
import com.quickcommerce.product.dto.ProductChangeRequest;
import com.quickcommerce.product.dto.ProductResponse;
import com.quickcommerce.product.entity.Product;
import com.quickcommerce.product.exception.ProductNotFoundException;
import com.quickcommerce.product.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private static final int MAX_PAGE_SIZE = 100;

    public ProductResponse createProduct(CreateProductRequest request){
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        Product savedProduct = productRepository.save(product);

        return toProductResponse(savedProduct);
    }

    public ProductResponse getProductById(Long productId){

        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));
        return toProductResponse(product);
    }

    public PaginatedResponse<ProductResponse> getActiveProducts(int page, int size){

        if(size <= 0 || page < 0) {
            throw new InvalidPaginationException(page,size);
        }

        int effectiveSize = Math.min(size, MAX_PAGE_SIZE);

        Pageable pageable = PageRequest.of(page, effectiveSize, Sort.by("productId"));
        Slice<Product> products = productRepository.findByIsActiveTrue(pageable);
        Slice<ProductResponse> productResponse = products.map(this::toProductResponse);
        return PaginatedResponse.from(productResponse);
    }

    public CursorPaginatedResponse<ProductResponse> getActiveProductsByCursor(
            Long cursor, int size) {

        if(cursor ==null || size <= 0 || cursor < 0) {
            throw new InvalidCursorPaginationException(cursor,size);
        }

        int effectiveSize = Math.min(size, MAX_PAGE_SIZE);

        Pageable pageable = PageRequest.of(0,effectiveSize,Sort.by("productId"));
        Slice<Product> products = productRepository.findByIsActiveTrueAndProductIdGreaterThan(cursor,pageable);
        Slice<ProductResponse> productResponse = products.map(this::toProductResponse);
        return CursorPaginatedResponse.from(productResponse,ProductResponse::getProductId);

    }

    @Transactional
    public ProductResponse updateProduct(Long productId, ProductChangeRequest productChangeRequest){
        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));

        if(productChangeRequest.getProductName() != null){
            product.setProductName(productChangeRequest.getProductName());
        }

        if(productChangeRequest.getDescription() != null){
            product.setDescription(productChangeRequest.getDescription());
        }

        if(productChangeRequest.getCategory() != null){
            product.setCategory(productChangeRequest.getCategory());
        }

        if(productChangeRequest.getPrice() != null){
            product.setPrice(productChangeRequest.getPrice());
        }

        return toProductResponse(product);
    }

    @Transactional
    public void deactivateProduct(Long productId) {

        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));
        product.setIsActive(false);
    }

    private ProductResponse toProductResponse(Product product) {

        return new ProductResponse(
                product.getProductId(),
                product.getProductName(),
                product.getDescription(),
                product.getCategory(),
                product.getPrice()
        );
    }
}
