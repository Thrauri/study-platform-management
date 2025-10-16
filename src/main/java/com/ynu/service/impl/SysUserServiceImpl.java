package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.OSS.service.Impl.FileUploadContext;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.utils.Result;
import com.ynu.mapper.SysUserMapper;
import com.ynu.mapper.converter.SysUserConverter;
import com.ynu.model.dto.SysUserDTO;
import com.ynu.model.entity.Permission;
import com.ynu.model.entity.Role;
import com.ynu.model.entity.SysUser;
import com.ynu.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
		implements SysUserService {

	@Autowired
	private SysUserMapper sysUserMapper;

	@Autowired
	private FileUploadContext fileUploadContext;

	@Autowired
	private SysUserConverter sysUserConverter;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
    public SysUser getUserByName(String username) {
        LambdaQueryWrapper<SysUser> lambdaQueryWrapper = Wrappers.lambdaQuery(SysUser.class);
        lambdaQueryWrapper.eq(SysUser::getUsername, username);

        // 执行查询
        SysUser user = sysUserMapper.selectOne(lambdaQueryWrapper);

        if (user == null) {
            System.out.println("查询结果为空");
        }
        return user;
    }

	@Override
	public SysUser getUserWithRolesAndPermissions(String username) {
		SysUser sysUser = sysUserMapper.selectUserWithRolesAndPermissionByUsername(username);
        return sysUser;
	}

	@Override
	public SysUser getUserInfo() {
		SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securitySysUser.getUsername();
		LambdaQueryWrapper<SysUser> lambdaQueryWrapper = Wrappers.lambdaQuery(SysUser.class);
		lambdaQueryWrapper.eq(SysUser::getUsername, username);
		SysUser sysUser = sysUserMapper.selectOne(lambdaQueryWrapper);
		sysUser.setPassword("");
		return sysUser;
	}

	@Override
	public String  updateAvatar(MultipartFile file, String type) {
		try {
			String url = fileUploadContext.uploadFile(file, type);
			SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String username = securitySysUser.getUsername();
			LambdaUpdateWrapper<SysUser> lambdaUpdateWrapper = Wrappers.lambdaUpdate(SysUser.class);
			lambdaUpdateWrapper.eq(SysUser::getUsername, username).set(SysUser::getAvatarUrl, url);
			sysUserMapper.update(null, lambdaUpdateWrapper);
			return url;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public Integer updateUserInfo(SysUserDTO sysUserDTO) {
		SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securitySysUser.getUsername();
		LambdaUpdateWrapper<SysUser> lambdaUpdateWrapper = Wrappers.lambdaUpdate(SysUser.class);
		lambdaUpdateWrapper.eq(SysUser::getUsername, username)
				.set(SysUser::getNickName, sysUserDTO.getNickName())
				.set(SysUser::getPhoneNumber, sysUserDTO.getPhoneNumber())
				.set(SysUser::getEmail, sysUserDTO.getEmail())
				.set(SysUser::getGenderCode, sysUserDTO.getGenderCode());

		return sysUserMapper.update(null, lambdaUpdateWrapper);
	}

	@Override
	public Integer updatePassword(String oldPassword, String newPassword) {
		SecuritySysUser securitySysUser = (SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securitySysUser.getUsername();
		LambdaQueryWrapper<SysUser> lambdaQueryWrapper = Wrappers.lambdaQuery(SysUser.class);
		lambdaQueryWrapper.eq(SysUser::getUsername, username);
		SysUser sysUser = sysUserMapper.selectOne(lambdaQueryWrapper);
		if (passwordEncoder.encode(sysUser.getPassword()).equals(oldPassword)){
			LambdaUpdateWrapper<SysUser> lambdaUpdateWrapper = Wrappers.lambdaUpdate(SysUser.class);
			lambdaUpdateWrapper.eq(SysUser::getUsername, username).set(SysUser::getPassword, newPassword);
			return sysUserMapper.update(null, lambdaUpdateWrapper);
		}
		throw new CustomBusinessException(1004, "请输入正确密码");
	}
}
