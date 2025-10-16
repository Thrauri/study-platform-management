package com.ynu.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@TableName("course")
@Data
@EqualsAndHashCode(callSuper = true)
public class Course extends BaseEntity {
	private String courseName;
	private String courseIntro;
	private String teacherName;
	private Integer maxCapacity;
	private String coverUrl;
	private Integer courseStatusCode;
	private Integer courseCategoryCode;
	private Double price;
	private String createByUsername;

	@TableField(exist = false)
	private Integer enrollmentCount;

	@TableField(exist = false)
	private List<Section> sections;

}
