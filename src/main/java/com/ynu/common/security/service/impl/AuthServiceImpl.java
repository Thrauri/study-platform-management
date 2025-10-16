package com.ynu.common.security.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.common.utils.JwtUtil;
import com.ynu.common.utils.Result;
import com.ynu.common.security.service.AuthService;


import com.ynu.common.security.constant.RedisKey;
import com.ynu.mapper.converter.PermissionConverter;
import com.ynu.mapper.converter.RoleConverter;
import com.ynu.mapper.converter.SysUserConverter;
import com.ynu.mapper.converter.UserConverter;
import com.ynu.mapper.UserMapper;
import com.ynu.model.dto.UserDTO;
import com.ynu.model.entity.SysUser;
import com.ynu.model.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


@Service
public class AuthServiceImpl implements AuthService {
    Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private SysUserConverter sysUserConverter;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleConverter roleConverter;

    @Autowired
    private PermissionConverter permissionConverter;



    @Override
    public Result login(String username, String password) {
        // 创建认证对象
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        // 执行认证认。证通过后，authenticate 会包含认证成功后的用户信息（包括 UserDetails）。
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);

        // 获取认证后的用户
        UserDetails userDetails = (UserDetails) authenticate.getPrincipal();

        // 根据不同的 UserDetails 类型来处理
        if (userDetails instanceof SecurityUser) {
            SecurityUser securityUser = (SecurityUser) userDetails;
            User user = securityUser.getUser();

            if (user.getUserStatusCode() == 0) {
                throw new CustomBusinessException(1001, "用户被禁用，请联系管理员");
            }
            // 设置用户状态
            user.setUserStatusCode(2);
            LambdaUpdateWrapper<User> updateWrapper = Wrappers.lambdaUpdate(User.class);
            updateWrapper.eq(User::getId, user.getId()).set(User::getUserStatusCode, user.getUserStatusCode());
            userMapper.update(null, updateWrapper);
            user.setPassword(""); // 清空密码

            // 生成 JWT
            // 以用户表的邮箱作为盐值（这里主要是为了程序更好扩展实际开发中盐值可以是一些特殊或唯一的标识）
            // 为空也可以，相当于直接使用uuid了
            String token = JwtUtil.createToken(null, username, JwtUtil.JWT_EXPIRE_TIME);
            redisTemplate.opsForValue().set(String.format(RedisKey.AUTH_TOKEN_KEY, username),
                    JSON.toJSONString(securityUser), JwtUtil.JWT_EXPIRE_TIME, TimeUnit.MILLISECONDS);
            // 返回结果
            Map<String, Object> map = new HashMap<>();
            map.put("token", token);
            map.put("userInfo", userConverter.INSTANCE.toVO(user));
            return Result.ok(map);
        } else if (userDetails instanceof SecuritySysUser) {
            SecuritySysUser securitySysUser = (SecuritySysUser) userDetails;
            SysUser sysUser = securitySysUser.getUser();
            sysUser.setPassword(""); // 清空密码

            // 生成 JWT
            String token = JwtUtil.createToken(null, username, JwtUtil.JWT_EXPIRE_TIME);
            redisTemplate.opsForValue().set(String.format(RedisKey.AUTH_TOKEN_KEY, username),
                    JSON.toJSONString(securitySysUser), JwtUtil.JWT_EXPIRE_TIME, TimeUnit.MILLISECONDS);

            // 返回结果
            Map<String, Object> map = new HashMap<>();
            map.put("token", token);
            map.put("userInfo", sysUserConverter.INSTANCE.toVO(sysUser));
            map.put("roles", roleConverter.INSTANCE.toVO(sysUser.getRoles()));
            map.put("permissions", permissionConverter.INSTANCE.toVO(sysUser.getPermissions()));
            return Result.ok(map);
        }
        // 如果都不是，返回一个通用的登录失败结果
        throw new CustomBusinessException(1001, "登录失败");
    }

    @Override
    public Result loginByEmail(String email, String password) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = Wrappers.lambdaQuery(User.class);
        lambdaQueryWrapper.eq(User::getEmail, email);
        User user = userMapper.selectOne(lambdaQueryWrapper);
        if (user == null){
            throw new CustomBusinessException(1002, "用户不存在");
        }
        return login(user.getUsername(), password);
    }

    @Override
    public Result register(UserDTO userDTO) {

        String username = userDTO.getUsername();
        String password = userDTO.getPassword();

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new CustomBusinessException(1002, "用户名或密码格式错误");
        }

        // 检查普通用户的用户名是否包含不合法符号（例如空格、特殊字符等）
        if (username.contains(" ") || !username.matches("^[a-zA-Z0-9]+$")) {
            throw new CustomBusinessException(1001, "用户名包含非法字符");
        }

        // DTO转换实体
        User user = userConverter.INSTANCE.toEntity(userDTO);
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername, user.getUsername());
        User loginUser = userMapper.selectOne(lambdaQueryWrapper);
        if (loginUser != null){
            throw new CustomBusinessException(1004, "用户名已存在");
        }

        if(StringUtils.hasText(user.getPassword())){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        user.setNickname(username);
        userMapper.insert(user);
        return Result.ok(null);
    }

    @Override
    public Result logout() {
        UserDetails userDetails = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (userDetails instanceof SecuritySysUser) {
            SecuritySysUser securitySysUser = (SecuritySysUser) userDetails;
            String username = securitySysUser.getUsername();
            redisTemplate.delete(String.format(RedisKey.AUTH_TOKEN_KEY, username));
            SecurityContextHolder.clearContext();
        }
        SecurityUser securityUser = (SecurityUser) userDetails;
        User user = securityUser.getUser();
        user.setUserStatusCode(1);
        LambdaUpdateWrapper<User> updateWrapper = Wrappers.lambdaUpdate(User.class);
        updateWrapper.eq(User::getId, user.getId()).set(User::getUserStatusCode, user.getUserStatusCode());
        userMapper.update(null, updateWrapper);
        redisTemplate.delete(String.format(RedisKey.AUTH_TOKEN_KEY, user.getUsername()));
        SecurityContextHolder.clearContext();
        return Result.ok();
    }
}
