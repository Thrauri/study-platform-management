package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.systemlog.SysLog;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.DictTypePageDTO;
import com.ynu.model.entity.DictionaryType;
import com.ynu.service.DictionaryTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dictionaryType")
public class DictionaryTypeController {

    @Autowired
    private DictionaryTypeService dictionaryTypeService;

    @GetMapping
    public Result findDictItem(@RequestParam String typeCode) {
        return Result.ok(dictionaryTypeService.findDictItemByCode(typeCode));
    }
    @PostMapping
    @SysLog("新增字典类型")
    public Result<Void>save(@RequestBody DictionaryType dictionaryType){
        dictionaryTypeService.save(dictionaryType);
        return  Result.ok();
    }
    @GetMapping("page")
    @SysLog("分页查询字典类型及字典项")
    public Result<List<DictionaryType>>page(DictTypePageDTO dictTypePageDTO){
        List<DictionaryType>dictionaryTypeList=dictionaryTypeService.getAll();
        return Result.ok(dictionaryTypeList);
    }
    @DeleteMapping("/delete/{typeId}")
    @SysLog("删除角色")
    public Result<Void>delete(@PathVariable("typeId") Long typeId){
        dictionaryTypeService.delete(typeId);
        return Result.ok();
    }

}
