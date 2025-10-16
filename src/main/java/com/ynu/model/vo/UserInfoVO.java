package com.ynu.model.vo;

import lombok.Data;

@Data
public class UserInfoVO {
    private String username;
    private String email;
    private String nickname;
    private String phoneNumber;
    private Integer genderCode;
    private String description;
    private String school;
    private String department;
    private String major;
    private String avatarUrl;
    private Integer userStatusCode;
}
