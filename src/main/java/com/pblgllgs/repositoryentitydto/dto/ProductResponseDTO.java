package com.pblgllgs.repositoryentitydto.dto;

import com.pblgllgs.repositoryentitydto.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 *
 * @author pblgl
 * Created on 18-04-2024
 *
 */
@Data
@AllArgsConstructor(staticName = "create")
@NoArgsConstructor
public class ProductResponseDTO {
    private Long id;
    private String productName;
    private String productDescription;
    private String productCategory;
    private ProductStatus productStatus;
}

