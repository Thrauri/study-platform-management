package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.systemlog.SysLog;
import com.ynu.model.dto.UserDTO;
import com.ynu.model.dto.UserPageDTO;
import com.ynu.model.entity.User;
import com.ynu.service.UserService;
import com.ynu.common.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;


    @GetMapping()
    @SysLog("获取用户基本信息")
    public Result getUserInfo(){
        return Result.ok(userService.getUserSimpleInfo());
    }

    @PostMapping("checkUsername")
    @SysLog("检查用户名是否重复")
    public Result checkUserName(@RequestParam String username){
        // 目的是前端输入框判断用户名是否重复，注册时额外需要再判断一次
        return Result.ok(userService.checkUserName(username));
    }

    @PostMapping("avatar")
    @SysLog("修改用户头像")
	public Result updateAvatar(@RequestParam("file") MultipartFile file,
	                           @RequestParam("type") String type) throws IOException {
		return Result.ok(userService.updateAvatar(file, type));
	}
    @DeleteMapping
    @SysLog("删除用户")
    public Result delete(){
        return Result.ok(userService.deleteUser());
    }

    @GetMapping("/detail")
    @SysLog("获取用户详细信息")
    public Result getUserDetail(){
        return Result.ok(userService.getUserDetail());
    }

    @GetMapping("/page")
    public Result<IPage<User>>getPage(UserPageDTO userPageDTO){
        IPage<User>userIPage=userService.getPageUser(userPageDTO);
        return Result.ok(userIPage);
    }
}
