package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @TableName enrollment
 */
@TableName(value ="enrollment")
@Data
@EqualsAndHashCode(callSuper = true)
public class Enrollment extends BaseEntity {
    private Integer courseId;

    private Integer studentId;

    private Integer isVerified;
}