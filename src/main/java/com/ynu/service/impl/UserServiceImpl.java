package com.ynu.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.OSS.service.Impl.FileUploadContext;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.mapper.converter.UserConverter;
import com.ynu.model.dto.UserDTO;
import com.ynu.model.dto.UserPageDTO;
import com.ynu.model.entity.User;
import com.ynu.model.vo.UserInfoVO;
import com.ynu.model.vo.UserVO;
import com.ynu.service.UserService;
import com.ynu.mapper.UserMapper;
import com.ynu.common.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


/**
* @author NQC
* @description 针对表【news_user】的数据库操作Service实现
* @createDate 2024-11-08 10:53:28
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private FileUploadContext fileUploadContext;


    @Override
    public UserVO getUserSimpleInfo() {
        // 此时 securityUser 就是在过滤器中传入的对象
        SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = securityUser.getUsername();
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(lambdaQueryWrapper);
        System.out.println(user);
        return userConverter.INSTANCE.toVO(user);
    }

    @Override
    public Boolean checkUserName(String username) {

        User loginUser = getUserByName(username);
        if (loginUser != null){
            throw new CustomBusinessException(1002, "用户名已存在");
        }
        return null;
    }


    @Override
    public User getUserByName(String username) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = Wrappers.lambdaQuery(User.class);
        lambdaQueryWrapper.eq(User::getUsername, username);
//        // 打印参数值
//        System.out.println("传递的用户名参数：" + username);
//        System.out.println("生成的 SQL 片段: " + lambdaQueryWrapper.getSqlSegment());
//        System.out.println("生成的 SQL : " + lambdaQueryWrapper);
        // 执行查询
        User user = userMapper.selectOne(lambdaQueryWrapper);
        System.out.println(user);
        if (user == null) {
            System.out.println("查询结果为空");
        }
        return user;
    }
    @Override
    public Integer deleteUser() {
        SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = securityUser.getUsername();
        LambdaQueryWrapper<User> lambdaQueryWrapper = Wrappers.lambdaQuery(User.class);
        lambdaQueryWrapper.eq(User::getUsername, username);
        int rows = userMapper.delete(lambdaQueryWrapper);
        if (rows < 1){
            throw new CustomBusinessException(1002, "用户不存在");
        }
        return rows;
    }

    @Override
    public UserInfoVO getUserDetail() {
        SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = securityUser.getUsername();
        LambdaQueryWrapper<User> lambdaQueryWrapper = Wrappers.lambdaQuery(User.class);
        lambdaQueryWrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(lambdaQueryWrapper);
        if (user == null){
            throw new CustomBusinessException(1002, "用户不存在");
        }
        return userConverter.INSTANCE.toUserInfoVO(user);
    }

    @Override
    public IPage<User> getPageUser(UserPageDTO userPageDTO) {
        Page<User> page = new Page<>(userPageDTO.getCurrent(), userPageDTO.getSize());
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();

        // 根据条件构建查询
        if (userPageDTO.getUserName() != null && !userPageDTO.getUserName().isEmpty()) {
            queryWrapper.like("username", userPageDTO.getUserName());
        }
        if (userPageDTO.getUserStatusCode() != null) {
            queryWrapper.eq("user_status_code", userPageDTO.getUserStatusCode());
        }

        return userMapper.selectPage(page, queryWrapper);
    }

    @Override
	public String updateAvatar(MultipartFile file, String type) {
		try {
			String url = fileUploadContext.uploadFile(file, type);
			SecurityUser securitySysUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String username = securitySysUser.getUsername();
			LambdaUpdateWrapper<User> lambdaUpdateWrapper = Wrappers.lambdaUpdate(User.class);
			lambdaUpdateWrapper.eq(User::getUsername, username).set(User::getAvatarUrl, url);
			userMapper.update(null, lambdaUpdateWrapper);
			return url;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}




