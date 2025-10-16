package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.SysLogDTO;
import com.ynu.model.entity.SysLog;
import com.ynu.service.SysLogService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class SysLogController {
    @Resource
    private SysLogService sysLogService;
    @GetMapping("page")
    public Result<IPage<SysLog>>page(SysLogDTO sysLogDTO){
        IPage<SysLog>sysLogIPage=sysLogService.page(sysLogDTO);
        return Result.ok(sysLogIPage);
    }
}
