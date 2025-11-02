package com.pblgllgs.repositoryentitydto.service;
/*
 *
 * @author pblgl
 * Created on 18-04-2024
 *
 */

import com.pblgllgs.repositoryentitydto.dto.ProductRequestDTO;
import com.pblgllgs.repositoryentitydto.dto.ProductResponseDTO;
import com.pblgllgs.repositoryentitydto.entity.Product;
import com.pblgllgs.repositoryentitydto.enums.ProductStatus;
import com.pblgllgs.repositoryentitydto.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<ProductResponseDTO> finAllProductStatus(ProductStatus status) {
        return productRepository.findByStatus(status);
    }

    public ProductResponseDTO save(ProductRequestDTO productRequestDTO) {
        Product product = new Product();
        BeanUtils.copyProperties(productRequestDTO, product);
        Product saved = productRepository.save(product);
        return ProductResponseDTO.create(
                saved.getId(),
                product.getProductName(),
                product.getProductDescription(),
                product.getProductCategory(),
                product.getProductStatus()
        );
    }

    public List<ProductResponseDTO> findAllProducts() {
        return productRepository.findAllProducts();
    }
}
