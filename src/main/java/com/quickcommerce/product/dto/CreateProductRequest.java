package com.quickcommerce.product.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class CreateProductRequest {

    @NotBlank(message = "Product name is required")
    @Size(max = 255, message = "Product name must not exceed 255 characters")
    private String productName;

    private String description;

    @Size(max = 100, message = "Category must not exceed 100 characters")
    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Price can't be empty or null")
    @PositiveOrZero(message = "Price value can't be negative")
    @Digits(integer = 10, fraction = 2, message = "Price must have at most 8 integer digits and 2 decimal places")
    private BigDecimal price;

}
