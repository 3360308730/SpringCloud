package com.example.controller;


import com.example.feign.ProductFeignClient;
import com.example.order.dto.OrderDTO;
import com.example.service.IOrderService;
import com.example.yaml.OrderYaml;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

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

}
