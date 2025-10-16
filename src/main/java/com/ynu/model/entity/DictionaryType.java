package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * @TableName dictionary_type
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value ="dictionary_type")
public class DictionaryType extends BaseEntity  {
    private String typeCode;

    private String typeName;

    private String description;

    @TableField(exist = false)
    private List<DictionaryItem> dictionaryItems;
}