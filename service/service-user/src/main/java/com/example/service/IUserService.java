package com.example.service;


import com.example.user.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.user.dto.UserDTO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-09-01
 */
public interface IUserService extends IService<User> {
    UserDTO getUserById(Integer userId);
}
