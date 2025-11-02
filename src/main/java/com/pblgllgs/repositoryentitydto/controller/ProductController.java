package com.pblgllgs.repositoryentitydto.controller;
/*
 *
 * @author pblgl
 * Created on 18-04-2024
 *
 */

import com.pblgllgs.repositoryentitydto.dto.ProductRequestDTO;
import com.pblgllgs.repositoryentitydto.dto.ProductResponseDTO;
import com.pblgllgs.repositoryentitydto.enums.ProductStatus;
import com.pblgllgs.repositoryentitydto.service.ProductService;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> save(@RequestBody ProductRequestDTO productRequestDTO) {
        return new ResponseEntity<>(productService.save(productRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{status}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByStatus(@PathVariable("status") ProductStatus productStatus) {
        return new ResponseEntity<>(productService.finAllProductStatus(productStatus), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<ProductResponseDTO>> getProducts() {
        return new ResponseEntity<>(productService.findAllProducts(), HttpStatus.OK);
    }
}
