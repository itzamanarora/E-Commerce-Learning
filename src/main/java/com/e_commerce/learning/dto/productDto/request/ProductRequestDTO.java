package com.e_commerce.learning.dto.productDto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequestDTO {

    @NotBlank(message = "Product name is required.")
    @Size(min = 2, max = 150, message = "Product name must be between 2 to 150 characters.")
    private String name;

    private String description;

    @NotBlank(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero.")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @NotBlank(message = "Stock Quantity is required.")
    @Min(value = 0, message = "Stock Quantity must be between 0 to 100.")
    private Integer stockQuantity;

    @NotBlank(message = "Category id is required.")
    private UUID categoryId;
}
