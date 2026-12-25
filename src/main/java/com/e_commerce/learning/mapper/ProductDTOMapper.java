package com.e_commerce.learning.mapper;

import com.e_commerce.learning.dto.productDto.request.ProductRequestDTO;
import com.e_commerce.learning.dto.productDto.response.ProductResponseDTO;
import com.e_commerce.learning.models.Product;

import java.util.List;

public class ProductDTOMapper {

    public static Product mapToProduct(ProductRequestDTO productRequestDTO) {
        return Product.builder()
                .name(productRequestDTO.getName())
                .description(productRequestDTO.getDescription())
                .price(productRequestDTO.getPrice())
                .stockQuantity(productRequestDTO.getStockQuantity())
                .build();
    }

    public static ProductResponseDTO mapToProductResponseDTO(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .updatedAt(product.getUpdatedAt())
                .createdAt(product.getCreatedAt())
                .category(product.getCategory())
                .build();
    }

    public static List<ProductResponseDTO> mapToProductListResponseDTO(List<Product> productList) {
        return productList.stream().map(ProductDTOMapper::mapToProductResponseDTO).toList();
    }
}
