package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.Resource;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResourceMapper extends BaseMapper<Resource> {
    @Select("select section_id, id as resource_id, resource_title,resource_description,storage_path ,display_order " +
            "from resource " +
            "where resource_type='video' and section_id=#{section_id} " +
            "order by display_order")
    List<Map<String, Object>> getVideoInfo(Integer sectionId);
    @Select("select section_id,id as resource_id,resource_title,resource_description,storage_path ,resource.resource_type " +
            "from resource " +
            "where resource_type !='video'  and section_id =#{section_id} " +
            "order by display_order")
    List<Map<String, Object>> getCourseResources(Integer sectionId);

    @Insert("insert into user_resource(user_id,resource_id,create_time,update_time,is_deleted) " +
            "values(#{id},#{resource_id},now(),now(),0) ")
    void recordResourcesUsed(Long id, Integer resource_id);
    @Select("select count(*) as'view_count' ,resource_title " +
            "from user_resource u left join resource s on u.resource_id = s.id " +
            "where resource_id=#{resourceId}")
    List<Map<String, Object>>  getCourseUsedSituation(Integer resourceId);

    @Select("SELECT ur.create_time as createTime, r.resource_title as resourceName " +
            "FROM resource r " +
            "JOIN user_resource ur ON r.id = ur.resource_id "+
            "WHERE r.is_deleted = 0 AND ur.is_deleted = 0 AND r.resource_type = 'video' ")
    List<Map<String, Object>> getAllVideoWatchTime();

    @Select("SELECT r.id, r.create_time as createTime, r.resource_title as resourceName , r.size as size, COUNT(*) as videoCount, c.course_name as courseName " +
            "FROM resource r " +
            "JOIN user_resource ur ON r.id = ur.resource_id "+
            "JOIN section s ON r.section_id = s.id "+
            "JOIN course c ON s.course_id = c.id "+
            "WHERE r.is_deleted = 0 AND ur.is_deleted = 0 AND r.resource_type = 'video' "+
            "GROUP BY r.id ")
    List<Map<String, Object>> getVideoList();

}


