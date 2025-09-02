package com.example.service;

import com.example.entity.Order;
import com.example.mapper.OrderMapper;
import com.example.order.dto.OrderDTO;
import com.example.product.entity.Product;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.user.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-09-02
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements IOrderService {
    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    RestTemplate restTemplate;
    @Override
    public OrderDTO create(Integer userId, Integer productId) {
        Product product = getProductFromRemote(productId);

        Order order = new Order();
        // 总金额=价格*数量
        BigDecimal price = product.getPrice();//价格
        int num = product.getNum();//数量
        order.setTotalAmount(price.multiply(new BigDecimal(num)));//总价
        order.setUserId(userId);
        order.setAddress("火星");
        save(order);
        OrderDTO orderDTO = new OrderDTO();
        BeanUtils.copyProperties(order, orderDTO);
        orderDTO.setId(order.getId());
        // 远程查询商品列表
        orderDTO.setProducts(List.of(product));
        //远程查询用户信息
        return orderDTO;

    }

    //远程调用获取商品信息
    public Product getProductFromRemote(Integer productId) {
        //1、获取到商品服务所在的所有机器IP+port
        List<ServiceInstance> instances = discoveryClient.getInstances("server-product");
        ServiceInstance instance = instances.get(0);
        //远程URL
        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/product/" + productId;
        System.out.println("远程请求："+ url);
        //2、给远程发送请求
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    public User getUserFromRemote(Integer userId) {
        //1、获取到商品服务所在的所有机器IP+port
        List<ServiceInstance> instances = discoveryClient.getInstances("server-user");
        ServiceInstance instance = instances.get(0);
        //远程URL
        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/user/" + userId;
        System.out.println("远程请求："+ url);
        //2、给远程发送请求
        User User = restTemplate.getForObject(url, User.class);
        return User;
    }
}
