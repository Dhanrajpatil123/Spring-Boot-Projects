package com.ecommerce.api.service;

import com.ecommerce.api.dto.request.ProductRequestDTO;
import com.ecommerce.api.dto.response.PageResponseDTO;
import com.ecommerce.api.dto.response.ProductResponseDTO;
import org.springframework.data.domain.Pageable;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO request);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO request);

    void deleteProduct(Long id);

    ProductResponseDTO getProductById(Long id);

    PageResponseDTO<ProductResponseDTO> getAllProducts(String search, Long categoryId, Pageable pageable);
}
