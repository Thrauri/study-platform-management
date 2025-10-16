package com.ynu.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ynu.common.utils.Result;
import com.ynu.model.entity.Course;
import com.ynu.model.entity.Section;
import com.ynu.model.vo.CourseVO;
import com.ynu.model.vo.SectionVO;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.web.multipart.MultipartFile;

import java.security.Provider;
import java.util.List;
import java.util.Map;

public interface CourseService {
    Long saveOrUpdateCourse(Course course);

    Object signUpCourse( Integer curseID);

    //查询报名：
    Object IsSignUpCourse(Integer curseID);

    Object getSignUpCourseInfo(Integer courseId);

    Object getCourseList(Integer course_category_code, Integer pageID, Integer count);

    Object getCourseTypeList();

//    Object deleteCourse(String username, Integer curseID);
//    Long saveOrUpdateCourse(Course course);

	String uploadCover(MultipartFile file, String type);

	List<SectionVO> getOutlines(Long courseId);

    CourseVO getSimpleInfoById(Long courseId);

    Integer deleteCourse(Long courseId);

    Object searchCourse(String keyWords);

    Object getTopCourseTypeList();

    Object getSecondCourseTypeList(Integer topTypeID);

	/**
	 * 下架课程接口
	 * @param courseId
	 * @return
	 */
	Integer changeCourseStatus(Long courseId, Integer status);

	/***
	 * 后台管理系统获取课程分页列表
	 * @param pageNum
	 * @param pageSize
	 * @param categoryCode
	 * @param statusCode
	 * @param daysAgo 记录具体几天前的课程列表
	 * @return
	 */
	Page<Course> getCoursePage4sys(Integer pageNum, Integer pageSize, String courseName, Integer categoryCode, Integer statusCode, Integer daysAgo);


	 Page<Course> getCoursePage(Integer pageNum, Integer pageSize, String courseName, Integer categoryCode, Integer statusCode);

	/**
	 * 课程管理员统计
	 * @return
	 */
	Map getCourseCount();
}
