package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.mapper.SysLogMapper;
import com.ynu.model.dto.SysLogDTO;
import com.ynu.model.entity.Role;
import com.ynu.model.entity.SysLog;
import com.ynu.service.SysLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {
    @Resource
    private SysLogMapper sysLogMapper;

    public void saveLog(SysLog entity) {
         sysLogMapper.insert(entity);
    }

    @Override
    public IPage<SysLog> page(SysLogDTO sysLogDTO) {
        Page<SysLog> page = new Page<>(sysLogDTO.getCurrent(), sysLogDTO.getSize());
        LambdaQueryWrapper<SysLog> lambdaQueryWrapper = new LambdaQueryWrapper<>();

//        if (sysLogDTO.getOperation() != null) {
//            lambdaQueryWrapper.eq(SysLog::getOperation, sysLogDTO.getOperation());
//        }

        if (sysLogDTO.getUserName() != null) {
            lambdaQueryWrapper.like(SysLog::getUsername, sysLogDTO.getUserName());
        }

        // 按创建时间降序排序
        lambdaQueryWrapper.orderByDesc(SysLog::getCreateTime);

        IPage<SysLog> sysLogIPage = baseMapper.selectPage(page, lambdaQueryWrapper);
        return sysLogIPage;
    }
}
