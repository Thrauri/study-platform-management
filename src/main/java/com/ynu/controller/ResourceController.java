package com.ynu.controller;

import com.ynu.common.utils.Result;
import com.ynu.model.entity.Resource;
import com.ynu.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/resource")
public class ResourceController {
    @Autowired
    private ResourceService resourceService;

    @PostMapping
    public Result create(@RequestBody Resource resource)
    {
        return Result.ok(resourceService.saveOrUpdateResource(resource));
    }

    @PostMapping("/upload")
    public Result upload(@RequestParam MultipartFile file,
                         @RequestParam String type){
        return Result.ok(resourceService.upload(file, type));
    }
    // 获取视频信息
    @GetMapping("getVideoInfo")
    public Result getVideoInfo(@RequestParam  Integer section_id ){
        return Result.ok(resourceService.getVideoInfo(section_id));
    }
    //  获取课程资料
    @GetMapping("getCourseResources")
    public Result getCourseResources(@RequestParam  Integer course_id ){
        return Result.ok(resourceService.getCourseResources(course_id));
    }
    @PostMapping ("recordResourcesUsed")
    public Result recordResourcesUsed(
            @RequestParam  Integer resource_id ){
        return Result.ok(resourceService.recordResourcesUsed(resource_id));
    }
    @GetMapping("getCourseUsedSituation")
    public Result getCourseUsedSituation(@RequestParam  Integer resource_id ){
        return Result.ok(resourceService.getCourseUsedSituation(resource_id));
    }

    @DeleteMapping
    public Result delete(@RequestParam Long resourceId){
        return Result.ok(resourceService.deleteResource(resourceId));
    }

}
