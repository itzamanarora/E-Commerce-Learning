package com.e_commerce.learning.controller;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.productDto.request.ProductRequestDTO;
import com.e_commerce.learning.dto.productDto.response.ProductResponseDTO;
import com.e_commerce.learning.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@Tag(name = "Product APIs")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    @Operation(
            summary = "Create a new product",
            description = "Creates a new product under an existing category using the provided product details, price, stock quantity, and category ID."
    )
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.saveProduct(productRequestDTO));
    }

    @GetMapping
    @Operation(
            summary = "Get all products",
            description = "Retrieves products with pagination, sorting, and optional name-based search. Supports filtering products across available categories."
    )
    public ResponseEntity<PageResponseDTO<ProductResponseDTO>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(productService.getAllProducts(page, pageSize, sortBy, search));
    }
}
