package com.example.feign.fallback;

import com.example.feign.UserFeignClient;
import com.example.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserFeignClientFallback implements UserFeignClient {
    @Override
    public User getUserById(Integer userId) {
        User user = new User();
        user.setNickName("用户不存在");
        user.setPhone("用户不存在");
        user.setGender("用户不存在");
        user.setId(userId);
        return user;
    }
}
