package com.ynu.model.vo;

import lombok.Data;

@Data
public class CourseVO {
    private Long id;
    private String courseName;
    private String courseIntro;
    private String teacherName;
    private Integer maxCapacity;
    private String coverUrl;
    private Integer courseCategoryCode;
    private Double price;
}
