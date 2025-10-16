package com.ynu.common.security.controller;

import com.alibaba.fastjson.JSONObject;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.service.AuthService;
import com.ynu.common.systemlog.SysLog;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

/**
 * TODO
 *
 * @Description 认证API
 **/
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Result login(@RequestBody JSONObject params) {
    	// 对于用户名/密码等敏感参数一律使用POST请求
        String username = params.getString("username");
        String password = params.getString("password");

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new CustomBusinessException(1002, "用户名或密码错误");
        }

        // 检查普通用户的用户名是否包含不合法符号（例如空格、特殊字符等）
        if (username.contains(" ") || !username.matches("^[a-zA-Z0-9]+$")) {
            throw new CustomBusinessException(1001, "用户名包含非法字符");
        }

        Result result = authService.login(username, password);
        return result;
    }

    @PostMapping("login/email")
    public Result loginByEmail(@RequestBody JSONObject params){
        String email = params.getString("email");
        String password = params.getString("password");

        if (!StringUtils.hasText(email) || !StringUtils.hasText(password)) {
            throw new CustomBusinessException(1002, "邮箱或密码错误");
        }
        return authService.loginByEmail(email, password);
    }

    // 管理员登录接口，不检查用户名是否使用了特殊符号，便于使用sys_加以区分
    @PostMapping("sysLogin")
    public Result sysLogin(@RequestBody JSONObject params){
    	String username = params.getString("username");
    	String password = params.getString("password");

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new CustomBusinessException(1002, "用户名或密码错误");
        }

    	Result result = authService.login(username, password);
    	return result;
    }
    @PostMapping("/register")
    public Result register(@RequestBody UserDTO userDTO){
        Result result = authService.register(userDTO);
        return result;
    }

    @GetMapping("/logout")
    public Result logout() {
        Result result = authService.logout();
    	return result;
    }


}
