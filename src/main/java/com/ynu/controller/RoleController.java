package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.systemlog.SysLog;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.RolePageDTO;
import com.ynu.model.entity.Permission;
import com.ynu.model.entity.Role;
import com.ynu.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {
    @Resource
    private RoleService roleService;

    /**
     * 分页查询角色
     * @param rolePageDTO
     * @return
     */
    @GetMapping("page")
    @SysLog("分页查询角色")
    public Result<IPage<Role>>getRolePage(RolePageDTO rolePageDTO){
        IPage<Role>roleIPage=roleService.getRolePage(rolePageDTO);
        return Result.ok(roleIPage);
    }

    /**
     * 通过角色id查询
     */
    @GetMapping("getInfo/{id}")
    public Result<Role>getRoleById(@PathVariable("id")Long id){
        Role role=roleService.getInfoById(id);
        return Result.ok(role);
    }
    /**
     * 通过id删除角色
     */
    @PostMapping("/delete")
    public Result <Void>delete(@RequestBody Long[] ids){
        roleService.delete(ids);
        return Result.ok();
    }
}
