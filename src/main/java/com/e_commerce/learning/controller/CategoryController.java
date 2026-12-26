package com.e_commerce.learning.controller;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.categoryDto.request.CategoryRequestDTO;
import com.e_commerce.learning.dto.categoryDto.response.CategoryResponseDTO;
import com.e_commerce.learning.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/category")
@Tag(name = "Category APIs")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/create")
    @Operation(
            summary = "Create a new Category",
            description = "Creates a new product category with the provided name and description."
    )
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryService.saveCategory(categoryRequestDTO));
    }

    @GetMapping
    @Operation(
            summary = "Get All Categories",
            description = "Retrieves categories with pagination, sorting, and optional name-based search."
    )
    public ResponseEntity<PageResponseDTO<CategoryResponseDTO>> getCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(categoryService.getAllCategories(page, pageSize, sortBy, search));
    }

    @GetMapping("/{categoryId}")
    @Operation(
            summary = "Get Category by Id",
            description = "Retrieves category by category UUID."
    )
    public ResponseEntity<CategoryResponseDTO> getCategory(@PathVariable UUID categoryId) {
        return ResponseEntity.ok(categoryService.getCategoryByCategoryId(categoryId));
    }
}
