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
 * @TableName dictionary_item
 */
@TableName(value ="dictionary_item")
@Data
@EqualsAndHashCode(callSuper = true)
public class DictionaryItem extends BaseEntity {
    private Integer dictTypeId;

    private Integer itemCode;

    private String itemName;

    private String description;

    private Integer parentItemId;

    private Integer sortOrder;

    private Integer isEnabled;

}