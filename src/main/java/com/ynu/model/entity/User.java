package com.ynu.model.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;


@TableName("user")
@EqualsAndHashCode(callSuper = true) // 显示调用父类的 equals 和 hashCode 方法
@Data
public class User extends BaseEntity{

    @TableField("username")
    private String username;

    private String password;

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