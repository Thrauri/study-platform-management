package com.ynu.model.vo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class VideoStatisticsVO {
    private LocalDate date;
    private Integer watchTimes;
}
