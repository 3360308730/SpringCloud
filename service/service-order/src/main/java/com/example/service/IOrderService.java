package com.example.service;

import com.example.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.order.dto.OrderDTO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-09-02
 */
public interface IOrderService extends IService<Order> {
    OrderDTO create(Integer userId, Integer productId);

}
