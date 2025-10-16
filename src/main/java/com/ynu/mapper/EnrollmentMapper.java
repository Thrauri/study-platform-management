package com.ynu.mapper;

import com.ynu.model.entity.Enrollment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

/**
* @author NQC
* @description 针对表【enrollment(报名信息表（中间表）)】的数据库操作Mapper
* @createDate 2024-12-21 20:12:44
* @Entity com.ynu.model.entity.Enrollment
*/
public interface EnrollmentMapper extends BaseMapper<Enrollment> {
    @Insert("insert into enrollment(student_id,course_id,  create_time, update_time, is_deleted, is_verified) " +
            "VALUES(#{id},#{curseID},NOW(),NOW(),0,1)")
    void signUpCourse(Long id, Integer curseID);
}




