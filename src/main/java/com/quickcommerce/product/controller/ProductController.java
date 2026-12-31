package com.quickcommerce.product.controller;

import com.quickcommerce.common.dto.CursorPaginatedResponse;
import com.quickcommerce.common.dto.PaginatedResponse;
import com.quickcommerce.product.dto.CreateProductRequest;
import com.quickcommerce.product.dto.ProductChangeRequest;
import com.quickcommerce.product.dto.ProductResponse;
import com.quickcommerce.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> CreateProducts(@Valid @RequestBody CreateProductRequest request){
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable("productId") Long productId){
        ProductResponse response = productService.getProductById(productId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<PaginatedResponse<ProductResponse>> getActiveProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size){
        PaginatedResponse<ProductResponse> response = productService.getActiveProducts(page,size);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable("productId") Long productId, @Valid @RequestBody ProductChangeRequest request){
        ProductResponse response = productService.updateProduct(productId,request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> DeactivateProducts(@PathVariable("productId") Long productId){
        productService.deactivateProduct(productId);
        return ResponseEntity.noContent().build();
    }


}
