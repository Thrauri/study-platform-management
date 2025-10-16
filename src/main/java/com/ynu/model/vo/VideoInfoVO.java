package com.ynu.model.vo;

import lombok.Data;

import java.time.LocalDate;
@Data
public class VideoInfoVO {
    private String resourceTitle;
    private String size;
    private String courseName;
    private Long watchAmount;
    private LocalDate createTime;

}
