package com.ynu.service.impl;

import com.ynu.mapper.CourseMapper;
import com.ynu.mapper.ResourceMapper;
import com.ynu.mapper.UserMapper;
import com.ynu.model.vo.*;
import com.ynu.service.CourseService;
import com.ynu.service.ResourceService;
import com.ynu.service.StatisticsService;
import com.ynu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;

@Service
public class StatisticsServiceImpl implements StatisticsService {
    @Autowired
    private CourseService courseService;
    @Autowired
    private ResourceService resourceService;
    @Autowired
    private UserService userService;
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ResourceMapper resourceMapper;

    @Override
    public StatisticsVO listStatistics(){
        StatisticsVO statisticsVO = new StatisticsVO();
        List<Map<String, Object>> courseList = courseMapper.getAllCourse();
        Integer courseAmount = 0;
        Integer courseMonthAmount = 0;
        for (Map<String, Object> course : courseList) {
            String courseName = (String) course.get("course_name");
            LocalDateTime createTime = (LocalDateTime) course.get("create_time");
            if(LocalDateTime.now().getMonthValue()==createTime.getMonthValue()){
                courseMonthAmount++;
            }
            courseAmount ++;
        }
        List<Map<String, Object>> userList = userMapper.getAllUser();
        Integer userAmount = userList.size();
        Integer monthWatchAmount = 0;
        List<Map<String, Object>> videoList = resourceMapper.getAllVideoWatchTime();
        for (Map<String, Object> video : videoList) {
            String videoName = (String) video.get("resourceName");
            LocalDateTime createTime = (LocalDateTime) video.get("createTime");
            if(LocalDateTime.now().getMonthValue()==createTime.getMonthValue()){
                monthWatchAmount++;
            }
        }
        statisticsVO.setCourseAmount(courseAmount);
        statisticsVO.setUserAmount(userAmount);
        statisticsVO.setMonthWatchAmount(monthWatchAmount);
        statisticsVO.setNewCourseAmount(courseMonthAmount);
        return statisticsVO;
    }

    @Override
    public List<CourseStatisticVO> listCourseStatistics(){
        List<CourseStatisticVO> courseStatisticVOList = new ArrayList<CourseStatisticVO>();
        List<Map<String, Object>> courseCounts = courseMapper.getCourseCount();
        for (Map<String, Object> course : courseCounts) {
            CourseStatisticVO courseStatisticVO = new CourseStatisticVO();
            String courseCategory = (String) course.get("category");
            Long courseAmount = (Long) course.get("course_count");
            courseStatisticVO.setCourseAmount(courseAmount);
            courseStatisticVO.setCourseCategory(courseCategory);
            courseStatisticVOList.add(courseStatisticVO);
        }
        return courseStatisticVOList;

    }

    @Override
    public List<VideoStatisticsVO> listVideoStatistics(){
        List<VideoStatisticsVO> videoStatisticVOList = new ArrayList<VideoStatisticsVO>();
        List<Map<String, Object>> videoList = resourceMapper.getAllVideoWatchTime();
        for (int i = 4; i > -1; i--) {
            VideoStatisticsVO videoStatisticsVO = new VideoStatisticsVO();
            videoStatisticsVO.setDate(LocalDateTime.now().toLocalDate().minusDays(i));
            videoStatisticsVO.setWatchTimes(0);
            videoStatisticVOList.add(videoStatisticsVO);
        }
        for (Map<String, Object> video : videoList) {
            String videoName = (String) video.get("resourceName");
            LocalDateTime createTime = (LocalDateTime) video.get("createTime");
            for(VideoStatisticsVO videoStatisticsVO: videoStatisticVOList){
                if(videoStatisticsVO.getDate().equals(createTime.toLocalDate())){
                    videoStatisticsVO.setWatchTimes(videoStatisticsVO.getWatchTimes() + 1);
                }
            }
        }
        return videoStatisticVOList;
    }

    @Override
    public List<CourseInfoVO>listCourseInfo(Integer course_category_code){
        List<CourseInfoVO> courseInfoVOList = new ArrayList<CourseInfoVO>();
        List<Map<String, Object>> courseList = courseMapper.getStatisticsCourseList(course_category_code);
        for (Map<String, Object> course : courseList) {
            CourseInfoVO courseInfoVO = new CourseInfoVO();
            courseInfoVO.setCourseName((String)course.get("courseName"));
            courseInfoVO.setTeacherName((String)course.get("teacherName"));
            courseInfoVO.setDate(((LocalDateTime)course.get("createTime")).toLocalDate());
            courseInfoVO.setStatus((String)course.get("status"));
            courseInfoVO.setPrice(((BigDecimal)course.get("price")).doubleValue());
            courseInfoVOList.add(courseInfoVO);
        }
        return courseInfoVOList;
    }

    @Override
    public List<VideoInfoVO>listVideoInfo(){
        List<VideoInfoVO> videoInfoVOList = new ArrayList<VideoInfoVO>();
        List<Map<String, Object>> videoList = resourceMapper.getVideoList();
        for (Map<String, Object> video : videoList) {
            VideoInfoVO videoInfoVO = new VideoInfoVO();
            videoInfoVO.setCourseName((String)video.get("courseName"));
            videoInfoVO.setResourceTitle((String)video.get("resourceName"));
            videoInfoVO.setSize((String)video.get("size"));
            videoInfoVO.setWatchAmount((Long)video.get("videoCount"));
            videoInfoVO.setCreateTime(((LocalDateTime)video.get("createTime")).toLocalDate());
            videoInfoVOList.add(videoInfoVO);
        }
        return videoInfoVOList;
    }

}
