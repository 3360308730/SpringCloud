package com.example.user.dto;

import lombok.Data;

@Data
public class UserDTO {
    /**
     * 用户id
     */
    private Integer id;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 性别
     */
    private String gender;
}
