package com.example.service;

import com.example.entity.Order;
import com.example.feign.ProductFeignClient;
import com.example.feign.UserFeignClient;
import com.example.mapper.OrderMapper;
import com.example.order.dto.OrderDTO;
import com.example.product.dto.ProductDTO;
import com.example.product.entity.Product;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.user.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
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
    @Autowired
    LoadBalancerClient loadBalancerClient;
    @Autowired
    private ProductFeignClient productFeignClient;
    @Autowired
    private UserFeignClient userFeignClient;
    @Override
    public OrderDTO create(Integer userId, Integer productId) {
        Product product = productFeignClient.getProductDTOById(productId);
        User user = userFeignClient.getUserById(userId);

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
        orderDTO.setNickName(user.getNickName());
        orderDTO.setPhone(user.getPhone());
        orderDTO.setGender(user.getGender());
        return orderDTO;

    }

    //远程调用获取商品信息
//    public Product getProductFromRemote(Integer productId) {
//        String url = "http://service-product/product/"+productId;
////        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
////        ServiceInstance instance = instances.get(0);
////        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
////        Product product = restTemplate.getForObject(url, Product.class);
//        return product;
//    }

//    public User getUserFromRemote(Integer userId) {
//        String url = "http://service-user/user/"+userId;
////        List<ServiceInstance> instances = discoveryClient.getInstances("service-user");
////        ServiceInstance instance = instances.get(0);
////        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/user/"+userId;
////        User User = restTemplate.getForObject(url, User.class);
//        return User;
//    }
}
