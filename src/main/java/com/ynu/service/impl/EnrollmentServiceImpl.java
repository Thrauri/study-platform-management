package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.model.entity.Enrollment;
import com.ynu.service.EnrollmentService;
import com.ynu.mapper.EnrollmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author NQC
* @description 针对表【enrollment(报名信息表（中间表）)】的数据库操作Service实现
* @createDate 2024-12-21 20:12:44
*/
@Service
public class EnrollmentServiceImpl extends ServiceImpl<EnrollmentMapper, Enrollment>
    implements EnrollmentService{

	@Autowired
	EnrollmentMapper enrollmentMapper;
	@Override
	public List<Enrollment> getEnrolmentsByStudentId(Long studentId) {
		LambdaQueryWrapper<Enrollment> queryWrapper = Wrappers.lambdaQuery(Enrollment.class);
		queryWrapper.eq(Enrollment::getStudentId, studentId);
		List<Enrollment> enrollments = enrollmentMapper.selectList(queryWrapper);

		if (enrollments != null && !enrollments.isEmpty()) return enrollments;

		throw new CustomBusinessException(1000, "没有报名的课程");
	}

	@Override
	public List<Enrollment> getEnrolmentsByCourseId(Long courseId) {
		LambdaQueryWrapper<Enrollment> queryWrapper = Wrappers.lambdaQuery(Enrollment.class);
		queryWrapper.eq(Enrollment::getCourseId, courseId);
		List<Enrollment> enrollments = enrollmentMapper.selectList(queryWrapper);

		if (enrollments != null) return enrollments;

		throw new CustomBusinessException(1000, "没有学生报名该课程");
	}
}




