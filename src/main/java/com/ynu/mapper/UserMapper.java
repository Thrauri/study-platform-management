package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
* @author NQC
* @createDate 2024-11-08 10:53:28
* @Entity com.nqc.pojo.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT * FROM user WHERE is_deleted = 0")
    List<Map<String, Object>> getAllUser();
}




