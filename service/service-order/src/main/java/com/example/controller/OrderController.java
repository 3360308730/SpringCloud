package com.example.controller;


import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.example.feign.ProductFeignClient;
import com.example.order.dto.OrderDTO;
import com.example.product.entity.Product;
import com.example.service.IOrderService;
import com.example.yaml.OrderYaml;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author author
 * @since 2025-09-02
 */
@RestController
//@RefreshScope //动态刷新
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private IOrderService orderService;
    @Autowired
    private OrderYaml orderYaml;

//    @Value("${order.timeout}")
//    private String orderTimeout;
//    @Value("${order.auto-confirm}")
//    private String orderAutofirm;

    @GetMapping("/config")
    public String getConfig() {
//        return "order.timeout=: " + orderTimeout + " order.auto-confirm=: " + orderAutofirm;
        return "order.timeout=: " + orderYaml.getTimeout() + " order.auto-confirm=: " + orderYaml.getAutoConfirm()+" order.dbUrl=: " + orderYaml.getDbUrl();
    }
    @GetMapping("/create")
    public OrderDTO create(@RequestParam Integer userId, @RequestParam Integer productId) {
        return orderService.create(userId,productId);
    }

    @GetMapping("/seckill")
    @SentinelResource(value = "seckill-order",fallback = "seckillFallback")
    public OrderDTO seckill(@RequestParam Integer userId, @RequestParam Integer productId) {
        return orderService.create(userId,productId);
    }

    public OrderDTO seckillFallback(Integer userId, Integer productId, Throwable e){
        OrderDTO order = new OrderDTO();
        order.setNickName("未知用户");
        order.setPhone("未知手机号");
        order.setGender("未知性别");
        Product product = new Product();
        product.setProductName("未知商品");
        product.setPrice(new BigDecimal(0));
        product.setId(productId);
        product.setOrderId(0);
        order.setProducts(List.of(product));
        order.setTotalAmount(new BigDecimal(0));
        order.setAddress("异常信息："+e.getClass());
        return order;
    }

    @GetMapping("/readDB")
    public String readDB() {
        return "读取成功";
    }

    @GetMapping("/writeDB")
    public String writeDB() {
        return "写入成功";
    }

}
