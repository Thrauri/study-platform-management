package com.ynu.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.Course;
import com.ynu.model.entity.Section;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

import java.util.List;

@Mapper
public interface CourseMapper extends BaseMapper<Course> {

    //课程类型
    @Select("select id as courseCategoryCode,item_name as courseTypeName " +
            "from dictionary_item  " +
            "where is_deleted=0 and dict_type_id=" +
                "(select id " +
                "from dictionary_type " +
                "where is_deleted=0 and type_name='课程分类')")
    List<Map<String, Object>> getCourseTypeList();
    //某类型的课程表
    @Select("SELECT id, course_name, teacher_name, cover_url ,course_category_code " +
            "FROM course " +
            "WHERE is_deleted = 0 AND course_category_code = #{course_category_code} " +
            "LIMIT #{offset}, #{count}")
    List<Map<String, Object>> getCourseList(Integer course_category_code, Integer offset, Integer count);

	List<Section> getOutlines(Long courseId);
  @Select("select c.id as courseID, course_name,cover_url,teacher_name,cover_url,course_intro,price,d.item_name as course_type " +
            "from course c left join dictionary_item  d on c.course_category_code=d.id " +
            "where c.is_deleted = 0 and c.id= #{courseId} ")
    List<Map<String, Object>> getSignUpCourseInfo(Integer courseId);
    @Select("SELECT c.id AS courseID, course_name, cover_url, teacher_name, cover_url, course_intro, price, d.item_name AS course_type " +
            "FROM course c " +
            "LEFT JOIN dictionary_item d ON c.course_category_code = d.id " +
            "WHERE c.is_deleted = 0 AND (c.course_name LIKE CONCAT('%', #{keyWords}, '%') OR c.course_name = #{keyWords})")
    List<Map<String, Object>> searchCourse(String keyWords);
    @Select("select id as courseCategoryCode,item_name as courseTypeName " +
            "from dictionary_item  " +
            "where is_deleted=0 and parent_item_id is null and dict_type_id=" +
            "(select id " +
            "from dictionary_type " +
            "where is_deleted=0 and type_name='课程分类')")
    List<Map<String, Object>> getTopCourseTypeList();
    @Select("select id as courseCategoryCode,item_name as courseTypeName " +
            "from dictionary_item  " +
            "where is_deleted=0 and parent_item_id=#{topTypeID} and dict_type_id=" +
            "(select id " +
            "from dictionary_type " +
            "where is_deleted=0 and type_name='课程分类')")
    List<Map<String, Object>> getSecondCourseTypeList(Integer topTypeID);

    @Select("select course_name,create_time from course WHERE is_deleted = 0")
    List<Map<String, Object>> getAllCourse();

    @Select("SELECT di.item_name as category, COUNT(*) as course_count " +
            "FROM course c " +
            "JOIN dictionary_item di ON c.course_category_code = di.id "+
            "WHERE c.is_deleted = 0 "+
            "GROUP BY di.item_name ")
    List<Map<String, Object>> getCourseCount();

    @Select("SELECT  c.course_name as courseName, c.teacher_name as teacherName, c.price as price ,di.item_name as status, c.create_time as createTime " +
            "FROM course c " +
            "JOIN dictionary_item di ON c.course_status_code = di.id "+
            "WHERE c.is_deleted = 0 AND course_category_code = #{course_category_code} ")
    List<Map<String, Object>> getStatisticsCourseList(Integer course_category_code);

}
