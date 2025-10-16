package com.ynu.controller;

import com.ynu.common.utils.Result;
import com.ynu.model.dto.SysUserDTO;
import com.ynu.model.entity.SysUser;
import com.ynu.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/sysUser")
public class SysUserController {
	@Autowired
	private SysUserService sysUserService;

	@GetMapping
	public Result getUserInfo() {
		return Result.ok(sysUserService.getUserInfo());
	}

	@PostMapping("avatar")
	public Result updateAvatar(@RequestParam("file") MultipartFile file,
	                           @RequestParam("type") String type) throws IOException {
		return Result.ok(sysUserService.updateAvatar(file, type));
	}

	@PutMapping
	public Result updateUserInfo(@RequestBody SysUserDTO sysUser){
		return Result.ok(sysUserService.updateUserInfo(sysUser));
	}

	@PutMapping("/pwd")
	public Result updatePassword(@RequestParam String oldPassword,
								 @RequestParam String newPassword){
		return Result.ok(sysUserService.updatePassword(oldPassword, newPassword));
	}
}
