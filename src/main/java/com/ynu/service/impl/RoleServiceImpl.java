package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.mapper.RoleMapper;
import com.ynu.mapper.SysUserMapper;
import com.ynu.model.dto.RolePageDTO;
import com.ynu.model.entity.Permission;
import com.ynu.model.entity.Role;
import com.ynu.model.entity.SysUser;
import com.ynu.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role>
		implements RoleService {
	@Resource
	private RoleMapper roleMapper;
	/**
	 * 分页查询角色
	 * @param rolePageDTO
	 * @return
	 */
	@Override
	public IPage<Role> getRolePage(RolePageDTO rolePageDTO) {
		Page<Role>page=new Page<>(rolePageDTO.getCurrent(), rolePageDTO.getSize());
		LambdaQueryWrapper<Role>lambdaQueryWrapper=new LambdaQueryWrapper<>();
		if (rolePageDTO.getRoleName() != null && !rolePageDTO.getRoleName().isEmpty()) {
			lambdaQueryWrapper.like(Role::getRoleName, rolePageDTO.getRoleName());
		}
		IPage<Role> rolePage = baseMapper.selectPage(page, lambdaQueryWrapper);
		return rolePage;
	}

	public Role getInfoById(Long id) {
		List<Permission> permissionList=roleMapper.getInfoById(id);
		Role role=getById(id);
		role.setPermissions(permissionList);
		return role;
	}

	@Override
	public void delete(Long[] roleIds) {
		List<Long>sysUserIds=roleMapper.selectByRoleIds(List.of(roleIds));
		if (sysUserIds!=null&&!sysUserIds.isEmpty()){
			throw new CustomBusinessException(1003,"该角色存在使用用户");
		}
		roleMapper.deleteBatchIds(Arrays.asList(roleIds));
	}
}
