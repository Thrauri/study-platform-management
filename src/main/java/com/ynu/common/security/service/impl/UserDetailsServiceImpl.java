package com.ynu.common.security.service.impl;

import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.model.entity.SysUser;
import com.ynu.model.entity.User;
import com.ynu.model.vo.UserVO;
import com.ynu.service.SysUserService;
import com.ynu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserService userService;

    @Autowired
    private SysUserService sysUserService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 如果用户名以 sys_ 开头，认为是系统用户
        if (username.startsWith("sys_")) {
            // 需要通过用户名直接获取相关角色和权限信息
            SysUser sysUser = sysUserService.getUserWithRolesAndPermissions(username);
            if (sysUser != null) {
                return new SecuritySysUser(sysUser); // 返回系统管理员的 UserDetails
            }
            throw new CustomBusinessException(1003 ,String.format("管理类员用户不存在", username));
        }

        User user = userService.getUserByName(username);

        if (null == user) {
            throw new CustomBusinessException(1003 ,String.format("用户不存在", username));
        }
        return new SecurityUser(user);
    }

}
