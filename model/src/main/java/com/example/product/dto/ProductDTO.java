package com.example.product.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDTO {

    /**
     * 商品id
     */
    private Integer id;

    /**
     * 商品价格
     */
    private BigDecimal price;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 购买数量
     */
    private Integer num;
}
