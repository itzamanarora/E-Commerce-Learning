package com.e_commerce.learning.service.serviceImpl;

import com.e_commerce.learning.dto.PageResponseDTO;
import com.e_commerce.learning.dto.productDto.request.ProductRequestDTO;
import com.e_commerce.learning.dto.productDto.response.ProductResponseDTO;
import com.e_commerce.learning.exception.category.CategoryNotFoundException;
import com.e_commerce.learning.mapper.PageDTOMapper;
import com.e_commerce.learning.mapper.ProductDTOMapper;
import com.e_commerce.learning.models.Category;
import com.e_commerce.learning.models.Product;
import com.e_commerce.learning.repository.CategoryRepository;
import com.e_commerce.learning.repository.ProductRepository;
import com.e_commerce.learning.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        Category category =
                categoryRepository.findById(productRequestDTO.getCategoryId())
                        .orElseThrow(() -> new CategoryNotFoundException("Category not found with this category Id."));

        Product mapToProduct = ProductDTOMapper.mapToProduct(productRequestDTO);
        mapToProduct.setCategory(category);

        Product savedProduct = productRepository.save(mapToProduct);
        log.info("Product saved successfully");

        return ProductDTOMapper.mapToProductResponseDTO(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponseDTO<ProductResponseDTO> getAllProducts(int page, int pageSize, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortBy).descending());

        Page<Product> productPage;

        if (search == null || search.isEmpty())
            productPage = productRepository.findAll(pageable);
        else
            productPage = productRepository.findByNameContainingIgnoreCase(search, pageable);

        Page<ProductResponseDTO> productResponseDTOPage = productPage.map(ProductDTOMapper::mapToProductResponseDTO);

        return PageDTOMapper.mapToPageResponse(productResponseDTOPage);
    }
}
