package com.e_commerce.learning.service;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.productDto.request.ProductRequestDTO;
import com.e_commerce.learning.dto.productDto.response.ProductResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO);

    PageResponseDTO<ProductResponseDTO> getAllProducts(int page, int pageSize, String sortBy, String search);
}
