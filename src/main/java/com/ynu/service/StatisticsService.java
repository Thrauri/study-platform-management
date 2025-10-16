package com.ynu.service;

import com.ynu.model.vo.*;

import java.util.List;

public interface StatisticsService {
    StatisticsVO listStatistics();
    List<CourseStatisticVO> listCourseStatistics();
    List<VideoStatisticsVO> listVideoStatistics();
    List<CourseInfoVO>listCourseInfo(Integer course_category_code);
    List<VideoInfoVO>listVideoInfo();
}
