package com.example.service;

import com.example.product.entity.Product;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.product.dto.ProductDTO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-09-02
 */
public interface IProductService extends IService<Product> {
    Product getProductsById(Integer productId);
}
