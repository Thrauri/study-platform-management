package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@TableName("sys_user")
@EqualsAndHashCode(callSuper = true) // 显示调用父类的 equals 和 hashCode 方法
@Data
public class SysUser extends BaseEntity {

    @TableField("username")
    private String username;

    private String password;

    private String email;

    private String nickName;

    private String phoneNumber;

    private Integer genderCode;

    private String avatarUrl;

    private String department;

    // 使用 @TableField 来获取关联角色
    @TableField(exist = false)  // 不直接映射为数据库字段
    private List<Role> roles;    // 用户的角色列表

    // 使用 @TableField 来获取关联权限
    @TableField(exist = false)  // 不直接映射为数据库字段
    private List<Permission> permissions;  // 用户的权限列表
}