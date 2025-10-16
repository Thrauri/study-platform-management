package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.Permission;
import com.ynu.model.entity.Role;

import java.util.List;

public interface RoleMapper extends BaseMapper<Role> {
    /**
     * 通过角色id查询权限信息
     * @param id
     * @return
     */
    List<Permission> getInfoById(Long id);

    /**
     * 通过角色id列表查找用户id
     * @param roleIds
     * @return
     */
    List<Long> selectByRoleIds(List<Long> roleIds);
}
