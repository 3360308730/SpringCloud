package com.example.feign;

import com.example.feign.fallback.ProductFeignClientFallback;
import com.example.product.dto.ProductDTO;
import com.example.product.entity.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-product",fallback = ProductFeignClientFallback.class)    //标明远程调用的服务名称
public interface ProductFeignClient {

    //mvc注解两套使用逻辑
    //1.标注在controller上，是接受这样的请求
    //2.标注在FeiginClient上，是发送这样的请求
    //发送get请求
    @GetMapping("/product/{productId}")
    Product getProductDTOById(@PathVariable Integer productId);
}
