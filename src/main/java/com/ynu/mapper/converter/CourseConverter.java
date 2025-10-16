package com.ynu.mapper.converter;

import com.ynu.model.entity.Course;
import com.ynu.model.vo.CourseVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CourseConverter {
    CourseConverter INSTANCE = Mappers.getMapper(CourseConverter.class);

    CourseVO toVO(Course course);
}
