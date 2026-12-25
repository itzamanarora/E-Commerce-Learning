package com.e_commerce.learning.mapper;

import com.e_commerce.learning.dto.PageResponseDTO;
import org.springframework.data.domain.Page;

public class PageDTOMapper {

    public static <T> PageResponseDTO<T> mapToPageResponse(Page<T> page) {
        return PageResponseDTO.<T>builder()
                .results(page.getContent())
                .page(page.getNumber())
                .pageSize(page.getSize())
                .count(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }
}
