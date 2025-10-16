package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.model.dto.RolePageDTO;
import com.ynu.model.entity.Role;

import java.util.List;

public interface RoleService {
    /**
     * 分页查询角色
     * @param rolePageDTO
     * @return
     */
    IPage<Role> getRolePage(RolePageDTO rolePageDTO);

    /**
     * 通过id查询角色信息
     * @param id
     * @return
     */
    Role getInfoById(Long id);

    void delete(Long[] roleIds);
}
