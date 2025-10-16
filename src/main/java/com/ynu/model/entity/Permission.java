package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("permission")
public class Permission extends BaseEntity {
    private String permissionName;
    private String permissionDescription;
}
