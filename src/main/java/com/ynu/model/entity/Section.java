package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("section")
public class Section extends BaseEntity {
	private Long courseId;
	private Long parentSectionId;
	private String sectionTitle;
	private String sectionDescription;
	private String sectionOrder;
	@TableField(exist = false)
	private List<Section> children;

	@TableField(exist = false)
	private List<Resource> resources;

}
