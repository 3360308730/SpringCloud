package com.example.feign.fallback;

import com.example.feign.ProductFeignClient;
import com.example.product.entity.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProductFeignClientFallback  implements ProductFeignClient {
    @Override
    public Product getProductDTOById(Integer productId) {
        System.out.println("兜底回调-----");
        Product product = new Product();
        product.setProductName("商品不存在");
        product.setNum(0);
        product.setPrice(new BigDecimal(0));
        product.setId(productId);
        product.setOrderId(0);
        return product;
    }
}
