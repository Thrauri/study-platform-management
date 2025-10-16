package com.ynu.controller;

import com.ynu.common.systemlog.SysLog;
import com.ynu.common.utils.Result;
import com.ynu.model.entity.DictionaryItem;
import com.ynu.service.DictionaryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dictionaryItem")
public class DictionaryItemController {

    @Autowired
    private DictionaryItemService dictionaryItemService;

    @GetMapping
    public Result findDictItems(@RequestParam String typeCode) {
        return Result.ok(dictionaryItemService.findDictItems(typeCode));
    }
    @PostMapping
    @SysLog("新增字典项目")
    public Result<Void> save(@RequestBody DictionaryItem dictionaryItem){
        dictionaryItemService.save(dictionaryItem);
        return Result.ok();
    }
    @DeleteMapping("/delete/{itemId}")
    @SysLog("删除字典项")
    public Result<Void>delete(@PathVariable("itemId")Long itemId){
        dictionaryItemService.delete(itemId);
        return Result.ok();
    }
}
