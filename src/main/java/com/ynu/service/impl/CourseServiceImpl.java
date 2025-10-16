package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.OSS.service.Impl.FileUploadContext;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.common.utils.Result;
import com.ynu.mapper.CourseMapper;
import com.ynu.mapper.EnrollmentMapper;
import com.ynu.mapper.SysUserMapper;
import com.ynu.mapper.UserMapper;
import com.ynu.mapper.converter.CourseConverter;
import com.ynu.mapper.converter.ResourceConverter;
import com.ynu.mapper.converter.SectionConverter;
import com.ynu.model.entity.*;
import com.ynu.model.vo.CourseVO;
import com.ynu.model.vo.ResourceVO;
import com.ynu.model.vo.SectionVO;
import com.ynu.service.CourseService;
import com.ynu.service.EnrollmentService;
import com.ynu.service.SectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course>
		implements CourseService {

	@Autowired
	private CourseMapper courseMapper;

	@Autowired
	private FileUploadContext fileUploadContext;

	@Autowired
	private SectionService sectionService;

	@Autowired
	private CourseConverter courseConverter;

	@Autowired
	private ResourceConverter resourceConverter;

	@Autowired
	private EnrollmentService enrollmentService;


//	CourseMapper courseMapper;

	@Autowired
	UserMapper userMapper;
	@Autowired
	SysUserMapper sysUserMapper;

	@Autowired
	EnrollmentMapper enrollmentMapper;
	@Override
	public Long saveOrUpdateCourse(Course course) {
		if (course.getId() == null) {
			SecuritySysUser securityUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String username = securityUser.getUsername();

			course.setCreateByUsername(username);
			int row = courseMapper.insert(course);
			if (row < 1) {
				throw new RuntimeException("创建章节失败");
			}
		} else {
			int row = courseMapper.updateById(course);
			if (row < 1) {
				throw new RuntimeException("更新章节失败");
			}
		}
		return course.getId();

	}

	@Override
	public String uploadCover(MultipartFile file, String type) {
		try {
			String url = fileUploadContext.uploadFile(file, type);
			return url;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * 该方法还有很大优化空间，目前后端操作复杂前端操作也复杂。
	 * 一种方法是后端分别返回各层map
	 * @param courseId
	 * @return
	 */

	@Override
	public List<SectionVO> getOutlines(Long courseId) {
		List<SectionVO> sectionVOs = sectionService.getSectionsByCourseId(courseId);

		// 存储待删除的元素
        List<SectionVO> toRemove = new ArrayList<>();

		for (SectionVO section1 : sectionVOs){
			// 有父节就添加上去
			if (section1.getParentSectionId() != null){
				for (SectionVO section2 : sectionVOs){
					if (section2.getId().equals(section1.getParentSectionId())){
						if (section2.getChildren() == null){
							section2.setChildren(new ArrayList<>());
						}
						//添加到列表子列表后，就要删除了，防止返回给前端的数据难处理
						section2.getChildren().add(section1);
						// 将section1加入待删除列表
                        toRemove.add(section1);
					}
				}
			}
			// 做了分层结构，一般来说只有有父节点id的才会有资源，但是为了防止没有资源就报错，所以下面这个函数就不写在循环里面了
			List<ResourceVO> resources = sectionService.getResourcesBySectionId(section1.getId());
			section1.setResources(resources);
		}

		// 批量删除
        sectionVOs.removeAll(toRemove);
		return sectionVOs;
	}

	@Override
	public CourseVO getSimpleInfoById(Long courseId) {
		LambdaQueryWrapper<Course> lambdaQueryWrapper = Wrappers.lambdaQuery(Course.class);
		lambdaQueryWrapper.eq(Course::getId, courseId);
		return courseConverter.INSTANCE.toVO(courseMapper.selectOne(lambdaQueryWrapper));
	}

	@Override
	public Object signUpCourse(Integer curseID) {
		SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securityUser.getUsername();
		System.out.println(username);

		QueryWrapper<User> queryWrapper = new QueryWrapper<>();
		queryWrapper.eq("username", username); // 根据名字查询
		// 执行查询
		User user = userMapper.selectOne(queryWrapper);
		System.out.println(user.getId());
//		Integer userID=new Integer(user.getId())
		enrollmentMapper.signUpCourse(user.getId(),curseID);

		return "报名成功";
	}
	//查询报名：
	@Override
	public Object IsSignUpCourse( Integer curseID) {
		SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securityUser.getUsername();
		QueryWrapper<User> queryWrapper = new QueryWrapper<>();
		queryWrapper.eq("username", username); // 根据名字查询
		// 执行查询
		User user = userMapper.selectOne(queryWrapper);
		Long userId=user.getId();
		System.out.println(userId);
		QueryWrapper<Enrollment> enrollmentQueryWrapper=new QueryWrapper<>();
		enrollmentQueryWrapper.eq("student_id", userId)
				.eq("course_id", curseID);

		Enrollment enrollment=enrollmentMapper.selectOne(enrollmentQueryWrapper);
		if (enrollment ==null){
			System.out.println("未报名");
			return "未报名";}
		else {
			System.out.println(enrollment);
			return "已报名";
		}
	}
	@Override
	public Object getSignUpCourseInfo(Integer courseId) {
//		返回课程报名信息
		return courseMapper.getSignUpCourseInfo(courseId);
	}

	@Override
	public Object getCourseList(Integer course_category_code, Integer pageID, Integer count) {
//		courseMapper.getCourseList(courseType,pageID,count);
		return courseMapper.getCourseList( course_category_code,pageID,count);

	}

	@Override
	public Object getCourseTypeList() {
		System.out.println("课程列表");
		return courseMapper.getCourseTypeList();
	}

//	@Override
//	public Object deleteCourse(String username, Integer curseID) {
//		QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
//		queryWrapper.eq("username",username);
//
//		SysUser sysUser= sysUserMapper.selectOne(queryWrapper);
//		if (sysUser!=null)
//		{
//			//逻辑删除：
//			UpdateWrapper<Course> updateWrapper=new UpdateWrapper<>();
//			updateWrapper.eq("id", 1L); // where id = 1
//
//		}
//		return null;
//	}

	@Override
	public Integer deleteCourse(Long courseId) {
		LambdaQueryWrapper<Course> lambdaQueryWrapper = Wrappers.lambdaQuery(Course.class);
		lambdaQueryWrapper.eq(Course::getId, courseId);
		// 删除课程后要将对应的章节和资源都删除掉
		sectionService.deleteSectionsByCourseId(courseId);
		int rows = courseMapper.delete(lambdaQueryWrapper);
		if (rows < 1){
			throw new CustomBusinessException(1000, "删除课程失败");
		}
		return rows;
	}

	@Override
	public Object searchCourse(String keyWords) {
		return courseMapper.searchCourse(keyWords);
	}

	@Override
	public Object getTopCourseTypeList() {
		return  courseMapper.getTopCourseTypeList();
	}

	@Override
	public Object getSecondCourseTypeList(Integer topTypeID) {
		return  courseMapper.getSecondCourseTypeList(topTypeID);
	}

//	@Override
//	public Integer deleteCourse(Long courseId) {
//		LambdaQueryWrapper<Course> lambdaQueryWrapper = Wrappers.lambdaQuery(Course.class);
//		lambdaQueryWrapper.eq(Course::getId, courseId);
//		// 删除课程后要将对应的章节和资源都删除掉
//		sectionService.deleteSectionsByCourseId(courseId);
//		int rows = courseMapper.delete(lambdaQueryWrapper);
//		if (rows < 1){
//			throw new CustomBusinessException(1000, "删除课程失败");
//		}
//		return rows;
//	}

	@Override
	public Integer changeCourseStatus(Long courseId, Integer status) {
		LambdaUpdateWrapper<Course> lambdaUpdateWrapper = Wrappers.lambdaUpdate(Course.class);
		lambdaUpdateWrapper.eq(Course::getId, courseId).set(Course::getCourseStatusCode, status);
		int rows = courseMapper.update(null, lambdaUpdateWrapper);
		if (rows < 1){
			throw new CustomBusinessException(1000, "下架课程失败");
		}
		return rows;
	}

	@Override
	public Page<Course> getCoursePage4sys(Integer pageNum, Integer pageSize,
	                                      String courseName, Integer categoryCode,
	                                      Integer statusCode, Integer daysAgo) {
		SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securitySysUser.getUsername();

		Page<Course> page = new Page<>(pageNum, pageSize);

		LambdaQueryWrapper<Course> queryWrapper = Wrappers.lambdaQuery(Course.class);
		// 判断名字是否为空，并使用模糊查询
		if (courseName != null && !courseName.isEmpty()){
			queryWrapper.like(Course::getCourseName, courseName);
		}
		if (categoryCode != null && categoryCode > 0){
			queryWrapper.eq(Course::getCourseCategoryCode, categoryCode);
		}

		if (statusCode != null && statusCode > 0){
			queryWrapper.eq(Course::getCourseStatusCode, statusCode);
		}

		if (daysAgo != null && daysAgo > 0) {
			LocalDateTime now = LocalDateTime.now();
			// 获取到具体几天前的时间(更新时间)
			LocalDateTime daysAgoTime = now.minusDays(daysAgo);
			queryWrapper.ge(Course::getUpdateTime, daysAgoTime);
		}
		queryWrapper.eq(Course::getCreateByUsername, username);

		// 要给课程表设置报名人数
		Page<Course> coursePage = this.page(page, queryWrapper);
		for (Course course : coursePage.getRecords()){
			course.setEnrollmentCount(enrollmentService.getEnrolmentsByCourseId(course.getId()).size());
		}
		return coursePage;
	}

	@Override
	public Page<Course> getCoursePage(Integer pageNum, Integer pageSize, String courseName, Integer categoryCode, Integer statusCode) {
		SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		User user = securityUser.getUser();

		Page<Course> page = new Page<>(pageNum, pageSize);

		LambdaQueryWrapper<Course> queryWrapper = Wrappers.lambdaQuery(Course.class);
		// 判断名字是否为空，并使用模糊查询
		if (courseName != null && !courseName.isEmpty()){
			queryWrapper.like(Course::getCourseName, courseName);
		}
		if (categoryCode != null && categoryCode > 0){
			queryWrapper.eq(Course::getCourseCategoryCode, categoryCode);
		}

		queryWrapper.ne(Course::getCourseStatusCode, 3).ne(Course::getCourseStatusCode, 4);

		// 查询课程报名表
		List<Enrollment> enrollments = enrollmentService.getEnrolmentsByStudentId(user.getId());
		queryWrapper.in(Course::getId, enrollments.stream().map(Enrollment::getCourseId).collect(Collectors.toList()));
		return this.page(page, queryWrapper);
	}

	@Override
	public Map getCourseCount() {
		SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securitySysUser.getUsername();

		// 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        // 获取一个月前的时间
        LocalDateTime oneMonthAgo = now.minusMonths(1);

		LambdaQueryWrapper<Course> queryWrapper1 = Wrappers.lambdaQuery(Course.class);
		LambdaQueryWrapper<Course> queryWrapper2 = Wrappers.lambdaQuery(Course.class);
		LambdaQueryWrapper<Course> queryWrapper3 = Wrappers.lambdaQuery(Course.class);
		LambdaQueryWrapper<Course> queryWrapper4 = Wrappers.lambdaQuery(Course.class);
		// 查询全部
		queryWrapper1.eq(Course::getCreateByUsername, username);
		// 查询一个月内创建的
		queryWrapper2.eq(Course::getCreateByUsername, username).ge(Course::getCreateByUsername, oneMonthAgo);
		// 查询待发布
		queryWrapper3.eq(Course::getCreateByUsername, username).eq(Course::getCourseStatusCode, 2);
		// 查询已下架
		queryWrapper4.eq(Course::getCreateByUsername, username).eq(Course::getCourseStatusCode, 41);
		Map map = new HashMap();
		map.put("all", courseMapper.selectCount(queryWrapper1));
		map.put("oneMonth", courseMapper.selectCount(queryWrapper2));
		map.put("toPublish", courseMapper.selectCount(queryWrapper3));
		map.put("offShelf", courseMapper.selectCount(queryWrapper4));

		return map;
	}
}
