package com.example.controller;


import com.example.order.dto.OrderDTO;
import com.example.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private IOrderService orderService;

    @GetMapping("/create")
    public OrderDTO create(@RequestParam Integer userId, @RequestParam Integer productId) {

        return orderService.create(userId,productId);
    }

}
