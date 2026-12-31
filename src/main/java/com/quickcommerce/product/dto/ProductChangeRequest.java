package com.quickcommerce.product.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@Setter
public class ProductChangeRequest {

    @Pattern(
            regexp = "(?s).*\\S.*",
            message = "Product name must not be blank"
    )
    @Size(max = 255, message = "Product name must not exceed 255 characters")
    private String productName;

    private String description;

    @Pattern(
            regexp = "(?s).*\\S.*",
            message = "Product name must not be blank"
    )
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @Digits(
            integer = 8,
            fraction = 2,
            message = "Price must have at most 8 integer digits and 2 decimal digits"
    )
    @PositiveOrZero(message = "Price value can't be negative")
    private BigDecimal price;

}
