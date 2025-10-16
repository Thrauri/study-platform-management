package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("role")
public class Role extends BaseEntity {

    private String roleName;
    private String roleDescription;

    // 使用 @TableField 来获取角色的权限
    @TableField(exist = false)  // 不直接映射为数据库字段
    private List<Permission> permissions;  // 角色的权限列表
}
