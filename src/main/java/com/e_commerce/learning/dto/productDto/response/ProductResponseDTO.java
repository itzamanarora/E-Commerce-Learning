package com.e_commerce.learning.dto.productDto.response;

import com.e_commerce.learning.models.Category;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDTO {
    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private Instant updatedAt;
    private Instant createdAt;
    private Category category;
}
