package com.ynu.controller;

import com.ynu.common.utils.Result;
import com.ynu.model.dto.*;
import com.ynu.model.vo.*;
import com.ynu.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("statistics")
@CrossOrigin
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/normal/get")
    public Result getStatistics() {

        return Result.ok(statisticsService.listStatistics());
    }

    @GetMapping("/course/get")
    public Result getCourseStatistics() {
        return Result.ok(statisticsService.listCourseStatistics());
    }


    @GetMapping("/video/get")
    public Result getVideoStatistics() {
        return Result.ok(statisticsService.listVideoStatistics());
    }

    @GetMapping("/course/list")
    public Result listCourseStatistics(@RequestParam("courseCategory") Integer courseCategory) {
        return Result.ok(statisticsService.listCourseInfo(courseCategory));
    }

    @GetMapping("/video/list")
    public Result listResourceStatistics() {
        return Result.ok(statisticsService.listVideoInfo());

    }
}
