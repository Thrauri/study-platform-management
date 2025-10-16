package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("resource")
public class Resource extends BaseEntity {
	private Long sectionId;
	private String resourceType;
	private String resourceTitle;
	private String resourceDescription;
	private String storagePath;
	private Integer displayOrder;
	private String size;
}
