package com.example.order.dto;

import com.example.product.dto.ProductDTO;
import com.example.product.entity.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDTO {
    /**
     * 订单id
     */
    private Integer id;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 性别
     */
    private String gender;

    /**
     * 订单地址
     */
    private String address;

    private List<Product> products;
}
