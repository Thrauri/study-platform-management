package com.ynu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.mapper.PermissionMapper;
import com.ynu.model.entity.Permission;
import com.ynu.service.PermissionService;
import org.springframework.stereotype.Service;

@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission>
		implements PermissionService {
}
