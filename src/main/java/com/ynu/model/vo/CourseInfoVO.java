package com.ynu.model.vo;

import lombok.Data;

import java.time.LocalDate;
@Data
public class CourseInfoVO {
    private String courseName;
    private String teacherName;
    private LocalDate date;
    private String status;
    private Double price;
}
