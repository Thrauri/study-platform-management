package com.ynu.service;

import com.ynu.common.utils.Result;
import com.ynu.model.dto.SysUserDTO;
import com.ynu.model.entity.SysUser;
import com.ynu.model.entity.User;
import org.springframework.web.multipart.MultipartFile;

public interface SysUserService {
	SysUser getUserByName(String username);
	SysUser getUserWithRolesAndPermissions(String username);

	SysUser getUserInfo();

	String updateAvatar(MultipartFile file, String type);

    Integer updateUserInfo(SysUserDTO sysUser);

	Integer updatePassword(String oldPassword, String newPassword);
}
