package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.Section;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface SectionMapper extends BaseMapper<Section> {
    @Select("select * from section where course_id=#{courseId}")
    List<Section> selectSectionsByCourseId(Integer courseId);
    @Select("select id as chapter_id, course_id, section_title, section_description " +
            "from section " +
            "where is_deleted=0 and parent_section_id is null and course_id=#{courseId} " +
            "order by id ")
    List<Map<String, Object>> getChapterList(Integer courseId);

    @Select("select id as section_id, course_id, section_title, section_description " +
            "from section " +
            "where is_deleted=0  and parent_section_id=#{chapterId}")
    List<Map<String, Object>> getSectionList(Integer chapterId);
}
