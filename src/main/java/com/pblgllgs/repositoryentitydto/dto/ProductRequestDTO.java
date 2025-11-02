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
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {
    private String productName;
    private String productDescription;
    private String productCategory;
    private ProductStatus productStatus;
}
