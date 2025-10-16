package com.ynu.common.security.entity;

import com.ynu.model.entity.SysUser;
import com.ynu.model.entity.Role;
import com.ynu.model.entity.Permission;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class SecuritySysUser implements UserDetails {
	private SysUser sysUser;
    private List<String> roles;
    private List<String> permissions;

    public SecuritySysUser(SysUser user) {
        this.sysUser = user;
        this.roles = user.getRoles().stream().map(Role::getRoleName).collect(Collectors.toList());
        this.permissions = user.getPermissions().stream()
                                   .map(Permission::getPermissionName)
                                   .collect(Collectors.toList());
    }

    public SysUser getUser() {
        return sysUser;
    }

    public void setUser(SysUser user) {
        this.sysUser = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 角色和权限合并为 GrantedAuthority 返回
        List<GrantedAuthority> authorities = new ArrayList<>();
        if (roles != null) {
            for (String role : roles) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role)); // 添加 ROLE_ 前缀
            }
        }
        if (permissions != null) {
            for (String permission : permissions) {
                authorities.add(new SimpleGrantedAuthority(permission));  // 直接添加权限
            }
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return sysUser.getPassword();
    }

    @Override
    public String getUsername() {
        return sysUser.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        // false 用户帐号已过期
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // false 用户帐号已被锁定
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // false 用户凭证已过期
        return true;
    }

    @Override
    public boolean isEnabled() {
        // false 用户已失效
        return true;
    }
}
