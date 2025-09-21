package com.example.feign;

import com.example.feign.fallback.UserFeignClientFallback;
import com.example.user.entity.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-user",fallback = UserFeignClientFallback.class)
public interface UserFeignClient {

    @GetMapping("/user/{userId}")
    User getUserById(@PathVariable Integer userId);
}
