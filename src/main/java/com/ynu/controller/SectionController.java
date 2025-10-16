package com.ynu.controller;

import com.ynu.common.utils.Result;
import com.ynu.model.entity.Section;
import com.ynu.service.SectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/section")
public class SectionController {

    @Autowired
    private SectionService sectionService;

    @PostMapping
    public Result saveOrUpdate(@RequestBody Section section)
    {
        return Result.ok(sectionService.saveOrUpdateSection(section));
    }

    @DeleteMapping
    public Result delete(@RequestParam Long sectionId)
    {
        return Result.ok(sectionService.deleteSection(sectionId));
    }

    // 获取课程章节
    @GetMapping("getChapterList")
    public Result getChapterList(@RequestParam  Integer courseId ){
        return Result.ok(sectionService.getChapterList(courseId));
    }
    // 获取小结
    @GetMapping("getSectionList")
    public Result getSectionList(@RequestParam   Integer chapterId ){
        return Result.ok(sectionService.getSectionList( chapterId));
    }



}
