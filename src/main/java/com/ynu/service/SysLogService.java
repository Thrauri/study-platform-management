package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.mapper.SysLogMapper;
import com.ynu.model.dto.SysLogDTO;
import com.ynu.model.entity.SysLog;

public interface SysLogService {
    void saveLog(SysLog sysLogEntity);

    IPage<SysLog> page(SysLogDTO sysLogDTO);
}
