package com.ynu.controller;


import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.systemlog.SysLog;
import com.ynu.common.utils.Result;
import com.ynu.model.entity.Course;
import com.ynu.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @PostMapping
    @SysLog("创建或更新课程")
    public Result create(@RequestBody Course course){
        return Result.ok(courseService.saveOrUpdateCourse(course));

    }

    //获取课程类型列表
    @GetMapping("getTopCourseTypeList")
    @SysLog("获取课程类型列表")
    public Result getTopCourseTypeList (){
        return Result.ok(courseService.getTopCourseTypeList());
//        return Result.ok(courseService.saveOrUpdateCourse(course));
    }
    @GetMapping("getSecondCourseTypeList")
    public Result getCourseTypeList (Integer topTypeID){
        return Result.ok(courseService.getSecondCourseTypeList(topTypeID));
//        return Result.ok(courseService.saveOrUpdateCourse(course));
    }

    @PostMapping("/uploadCover")
    @SysLog("上传封面")
    public Result uploadCover(@RequestParam MultipartFile file,
                @RequestParam String type){
        return Result.ok(courseService.uploadCover(file, type));
    }

    @GetMapping("/outline")
    @SysLog("获取课程大纲")
    public Result getOutlines(@RequestParam Long courseId){
        return Result.ok(courseService.getOutlines(courseId));
    }

    @GetMapping
    @SysLog("获取课程基本信息")
    public Result getCourseSimpleInfo(@RequestParam Long courseId){
        return Result.ok(courseService.getSimpleInfoById(courseId));
    }

	@DeleteMapping
    @SysLog("删除课程")
    public Result delete(@RequestParam Long courseId){
        return Result.ok(courseService.deleteCourse(courseId));
    }

    //返回课程条目，分页(简化信息图片，作者，名称)
    @GetMapping("getCourseList")
    @SysLog("获取课程条目，分页(简化信息图片，作者，名称)")
    public Result getCourseList (
            @RequestParam  Integer course_category_code,
            @RequestParam  Integer pageID,
            @RequestParam  Integer count
            ){
        return Result.ok(courseService.getCourseList(course_category_code,pageID,count));
    }

    //返回课程报名详细信息
    @GetMapping("getSignUpCourseInfo")
    @SysLog("返回课程报名详细信息")
    public Result getSignUpCourseInfo (
            @RequestParam  Integer courseID
    ){
        return Result.ok(courseService.getSignUpCourseInfo(courseID));
    }

    @PutMapping("/{courseId}/{status}")
    @SysLog("修改课程状态")
    public Result changeCourseStatus(@PathVariable Long courseId, @PathVariable Integer status){
        return Result.ok(courseService.changeCourseStatus(courseId, status));
    }

    //报名课程
    @PostMapping("signUpCourse")
    @SysLog("报名课程")
    public Result signUpCourse(@RequestHeader(name = "Authorization")String token,
                               @RequestParam  Integer courseId )
    {
        return Result.ok(courseService.signUpCourse(courseId));
    }

//    查看是否报名课程IsSignUpCourse
    @GetMapping("IsSignUpCourse")
    @SysLog("查看是否报名课程IsSignUpCourse")
    public Result IsSignUpCourse(@RequestHeader(name = "Authorization")String token,
                           @RequestParam  Integer courseID ){

    return Result.ok(courseService.IsSignUpCourse(courseID));
}



//    // 获取视频信息
//    @GetMapping("getVideoInfo")
//    public Result getVideoInfo(@RequestParam  Integer courseId ){
//        return Result.ok();
//    }
//    //  获取课程资料
//    @GetMapping("getCourseResources")
//    public Result getCourseResources(@RequestParam  Integer courseId ){
//        return Result.ok();
//    }
    // 更新学习进度
//    @GetMapping("updateProgress")
//    public Result updateProgress(@RequestParam  Integer courseId ){
//        return Result.ok();
//    }
//                           @RequestParam  Integer courseID ){
////        SecuritySysUser securitySysUser=(SecuritySysUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
////        String username=securitySysUser.getUsername();
////    System.out.println(username);
//        return Result.ok(courseService.IsSignUpCourse(courseID));
//    }

    @GetMapping("list4sys")
    @SysLog("管理员获取课程条目，分页(简化信息图片，作者，名称)")
    public Result list4sys(@RequestParam(defaultValue = "1") Integer pageNum,
                           @RequestParam(defaultValue = "10") Integer pageSize,
                           @RequestParam(required = false) String courseName,
                           @RequestParam(required = false) Integer categoryCode,
                           @RequestParam(required = false) Integer statusCode,
                           @RequestParam(required = false) Integer daysAgo) {
        return Result.ok(courseService.getCoursePage4sys(pageNum, pageSize, courseName, categoryCode, statusCode, daysAgo ));
    }

    @GetMapping("list")
    @SysLog("获取课程条目，分页(简化信息图片，作者，名称)")
    public Result list(@RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       @RequestParam(required = false) String courseName,
                       @RequestParam(required = false) Integer categoryCode,
                       @RequestParam(required = false) Integer statusCode) {
    	return Result.ok(courseService.getCoursePage(pageNum, pageSize, courseName, categoryCode, statusCode));
    }

    @GetMapping("count")
    @SysLog("获取各个状态的课程数量")
    public Result getCourseCount(@RequestParam(required = false) Integer statusCode) {
        return Result.ok(courseService.getCourseCount());
    }
    @GetMapping("searchCourse")
    @SysLog("搜索课程")
    public Result searchCourse(@RequestParam  String KeyWords ){
        return Result.ok(courseService.searchCourse(KeyWords));
    }

}
