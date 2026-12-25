package com.e_commerce.learning.dto.categoryDto.response;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponseDTO {
    private UUID id;
    private String name;
    private String description;
    private Instant updatedAt;
    private Instant createdAt;
}
