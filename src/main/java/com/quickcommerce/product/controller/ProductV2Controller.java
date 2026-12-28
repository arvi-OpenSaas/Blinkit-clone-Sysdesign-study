package com.quickcommerce.product.controller;

import com.quickcommerce.common.dto.CursorPaginatedResponse;
import com.quickcommerce.product.dto.ProductResponse;
import com.quickcommerce.product.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequiredArgsConstructor
@Controller
@RequestMapping("/api/v2/products")
public class ProductV2Controller {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<CursorPaginatedResponse<ProductResponse>> getActiveProductsByCursor(
            @RequestParam(defaultValue = "0") Long cursor,
            @RequestParam(defaultValue = "20") int size){
        CursorPaginatedResponse<ProductResponse> response = productService.getActiveProductsByCursor(cursor,size);
        return ResponseEntity.ok(response);
    }
}
