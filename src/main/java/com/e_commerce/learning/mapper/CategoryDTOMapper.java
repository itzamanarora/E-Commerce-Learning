package com.e_commerce.learning.mapper;

import com.e_commerce.learning.dto.categoryDto.request.CategoryRequestDTO;
import com.e_commerce.learning.dto.categoryDto.response.CategoryResponseDTO;
import com.e_commerce.learning.models.Category;

import java.util.List;

public class CategoryDTOMapper {

    public static Category mapToCategory(CategoryRequestDTO categoryRequestDTO) {
        return Category.builder()
                .name(categoryRequestDTO.getName())
                .description(categoryRequestDTO.getDescription())
                .build();
    }

    public static CategoryResponseDTO mapToCategoryResponseDTO(Category category) {
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .updatedAt(category.getUpdatedAt())
                .createdAt(category.getCreatedAt())
                .build();
    }

    public static List<CategoryResponseDTO> mapToListCategoryResponseDTO(List<Category> categoryList) {
        return categoryList.stream().map(CategoryDTOMapper::mapToCategoryResponseDTO).toList();
    }
}
