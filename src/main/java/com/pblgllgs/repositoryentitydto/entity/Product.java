package com.pblgllgs.repositoryentitydto.entity;
/*
 *
 * @author pblgl
 * Created on 18-04-2024
 *
 */

import com.pblgllgs.repositoryentitydto.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_products")
@AllArgsConstructor(staticName = "create")
@Data
@NoArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, name = "product_name")
    private String productName;
    @Column(nullable = false, name = "product_description")
    private String productDescription;
    @Column(nullable = false, name = "product_category")
    private String productCategory;
    @Column(nullable = false, name = "product_status")
    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus;
}
