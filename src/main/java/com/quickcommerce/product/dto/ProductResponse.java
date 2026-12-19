package com.quickcommerce.product.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Getter
public class ProductResponse {

    private final Long productId;
    private final String productName;
    private final String description;
    private final String category;
    private final BigDecimal price;

}
