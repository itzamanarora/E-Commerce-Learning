package com.e_commerce.learning.service.serviceImpl;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.productDto.request.ProductRequestDTO;
import com.e_commerce.learning.dto.productDto.response.ProductResponseDTO;
import com.e_commerce.learning.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {
    @Override
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        return null;
    }

    @Override
    public PageResponseDTO<ProductResponseDTO> getAllProducts(int page, int pageSize, String sortBy, String search) {
        return null;
    }
}
