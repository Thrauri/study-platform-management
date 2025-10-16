package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.utils.Result;
import com.ynu.model.entity.DiscussionThread;
import com.ynu.model.vo.DiscussionThreadVO;
import com.ynu.service.DiscussionThreadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/discussionthread")
public class DiscussionThreadController {

    @Autowired
    private DiscussionThreadService postService;

    /**
     * 获取课程帖子
     */
    @GetMapping("/getCoursePost")
    public Result<IPage<DiscussionThreadVO>> getAllRoot(@RequestParam Long courseId,
                                                      @RequestParam Integer page,
                                                      @RequestParam Integer size) {
        IPage<DiscussionThreadVO> commentsPage = postService.getCourseThread(courseId, page, size);
        return Result.ok(commentsPage);
    }


    /**
     * 获取我的帖子
     */
    @GetMapping("/getMyPost")
    public Result<IPage<DiscussionThreadVO>> getChildren(@RequestParam Long userId,
                                               @RequestParam Integer page,
                                               @RequestParam Integer size) {
        IPage<DiscussionThreadVO> commentsPage = postService.getMyThread(userId, page, size);
        return Result.ok(commentsPage);
    }

    /**
     * 建立帖子
     */
    @PostMapping("/add")
    public Result addComment(@RequestHeader(name = "Authorization")String token,
                             @RequestBody DiscussionThread comment) {
        return Result.ok(postService.addThread(comment));
    }

    /**
     * 删除帖子
     */
    @DeleteMapping("/delete")
    public Result deleteComment(@RequestParam Long Id) {
        Boolean success = postService.deleteThread(Id);
        if (success) {
            return Result.ok("帖子删除成功！");
        } else {
            return Result.fail("帖子删除失败！");
        }
    }
}
