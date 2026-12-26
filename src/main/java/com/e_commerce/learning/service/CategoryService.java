package com.e_commerce.learning.service;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.categoryDto.request.CategoryRequestDTO;
import com.e_commerce.learning.dto.categoryDto.response.CategoryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface CategoryService {
    CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO);

    PageResponseDTO<CategoryResponseDTO> getAllCategories(int page, int pageSize, String sortBy, String search);

    CategoryResponseDTO getCategoryByCategoryId(UUID categoryId);
}
