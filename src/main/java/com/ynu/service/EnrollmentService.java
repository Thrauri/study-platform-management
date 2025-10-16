package com.ynu.service;

import com.ynu.model.entity.Enrollment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author NQC
* @description 针对表【enrollment(报名信息表（中间表）)】的数据库操作Service
* @createDate 2024-12-21 20:12:44
*/
public interface EnrollmentService extends IService<Enrollment> {

	/**
	 * 中间表实体接口，便于查询多对多关系
	 * @param studentId
	 * @return
	 */
	List<Enrollment> getEnrolmentsByStudentId(Long studentId);

	List<Enrollment> getEnrolmentsByCourseId(Long courseId);
}
