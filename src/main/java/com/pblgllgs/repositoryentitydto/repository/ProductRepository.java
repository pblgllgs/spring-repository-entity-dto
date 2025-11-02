package com.pblgllgs.repositoryentitydto.repository;
/*
 *
 * @author pblgl
 * Created on 18-04-2024
 *
 */

import com.pblgllgs.repositoryentitydto.dto.ProductResponseDTO;
import com.pblgllgs.repositoryentitydto.entity.Product;
import com.pblgllgs.repositoryentitydto.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
            select new com.pblgllgs.repositoryentitydto.dto.ProductResponseDTO(
            p.id,
            p.productName,
            p.productDescription,
            p.productCategory,
            p.productStatus
            )
            from Product p
            where p.productStatus = :productStatus
            """)
    List<ProductResponseDTO> findByStatus(ProductStatus productStatus);

    @Query("""
            select new com.pblgllgs.repositoryentitydto.dto.ProductResponseDTO(
            p.id,
            p.productName,
            p.productDescription,
            p.productCategory,
            p.productStatus
            )
            from Product p
            """)
    List<ProductResponseDTO> findAllProducts();

}
