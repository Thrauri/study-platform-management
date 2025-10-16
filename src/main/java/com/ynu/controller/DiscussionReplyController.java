package com.ynu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.utils.Result;
import com.ynu.model.entity.DiscussionReply;
import com.ynu.model.vo.DiscussionReplyVO;
import com.ynu.service.DiscussionReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class DiscussionReplyController {

    @Autowired
    private DiscussionReplyService commentsService;


    @GetMapping("/root")
    public Result<IPage<DiscussionReplyVO>> getAllRoot(@RequestParam("threadId") Long threadId,
                                                     @RequestParam("page") Integer page,
                                                     @RequestParam("size") Integer size) {
        IPage<DiscussionReplyVO> commentsPage = commentsService.getTopComments(threadId, page, size);
        return Result.ok(commentsPage);
    }


    /**
     * 获取子评论
     */
    @GetMapping("/children")
    public Result<IPage<DiscussionReplyVO>> getChildren(@RequestParam("rootCommentId") Long rootCommentId,
                                               @RequestParam("page") Integer page,
                                               @RequestParam("size") Integer size) {
        IPage<DiscussionReplyVO> commentsPage = commentsService.getSubComments(rootCommentId, page, size);
        return Result.ok(commentsPage);
    }
    /**
     * 获取评论
     */
    @PostMapping("/add")
    public Result addComment(@RequestBody DiscussionReply comment) {
        return Result.ok(commentsService.addComment(comment));
    }

    @DeleteMapping("/delete")
    public Result deleteComment(@RequestParam Long Id) {
        Boolean success = commentsService.deleteComment(Id);
        if (success) {
            return Result.ok("评论删除成功！");
        } else {
            return Result.fail("评论删除失败！");
        }
    }
}
