package com.e_commerce.learning.service.serviceImpl;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.categoryDto.request.CategoryRequestDTO;
import com.e_commerce.learning.dto.categoryDto.response.CategoryResponseDTO;
import com.e_commerce.learning.exception.category.CategoryNotFoundException;
import com.e_commerce.learning.mapper.CategoryDTOMapper;
import com.e_commerce.learning.mapper.PageDTOMapper;
import com.e_commerce.learning.models.Category;
import com.e_commerce.learning.repository.CategoryRepository;
import com.e_commerce.learning.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @Override
    @Transactional
    public CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO) {
        Category savedCategory = categoryRepository.save(
                CategoryDTOMapper.mapToCategory(categoryRequestDTO));

        log.info("Category created successfully: {}", categoryRequestDTO.getName());
        return CategoryDTOMapper.mapToCategoryResponseDTO(savedCategory);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponseDTO<CategoryResponseDTO> getAllCategories(int page, int pageSize, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortBy).descending());

        Page<Category> categoryPage;

        if (search == null || search.isEmpty()) {
            categoryPage = categoryRepository.findAll(pageable);
        } else {
            categoryPage = categoryRepository.findByNameContainingIgnoreCase(search, pageable);
        }

        Page<CategoryResponseDTO> categoryResponseDTOPage =
                categoryPage.map(CategoryDTOMapper::mapToCategoryResponseDTO);

        return PageDTOMapper.mapToPageResponse(categoryResponseDTOPage);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponseDTO getCategoryByCategoryId(UUID categoryId) {
        return CategoryDTOMapper.mapToCategoryResponseDTO(
                categoryRepository.findById(categoryId)
                        .orElseThrow(() -> new CategoryNotFoundException("Category Not Found with this category Id.")
                        ));
    }
}
