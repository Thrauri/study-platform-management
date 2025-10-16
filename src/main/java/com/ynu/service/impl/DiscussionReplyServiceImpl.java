package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.mapper.DiscussionReplyMapper;
import com.ynu.model.entity.DiscussionReply;
import com.ynu.model.vo.DiscussionReplyVO;
import com.ynu.service.DiscussionReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DiscussionReplyServiceImpl extends ServiceImpl<DiscussionReplyMapper, DiscussionReply>
        implements DiscussionReplyService {

    @Autowired
    private DiscussionReplyMapper commentsMapper;


    @Override
    public IPage<DiscussionReplyVO> getTopComments(Long threadId, Integer currentPage, Integer size) {
        int offset = (currentPage - 1) * size;
        List<DiscussionReplyVO> comments = commentsMapper.getAllRoot(threadId, offset, size);
        long total = comments.size(); // 假设后续优化为总条数的查询
        return new Page<DiscussionReplyVO>().setRecords(comments).setTotal(total).setCurrent(currentPage).setSize(size);
    }

    @Override
    public IPage<DiscussionReplyVO> getSubComments(Long rootCommentId, Integer currentPage, Integer size) {
        int offset = (currentPage - 1) * size;
        List<DiscussionReplyVO> comments = commentsMapper.getChildren(rootCommentId, offset, size);
        long total = comments.size(); // 假设后续优化为总条数的查询
        return new Page<DiscussionReplyVO>().setRecords(comments).setTotal(total).setCurrent(currentPage).setSize(size);
    }

    @Override
    public Long addComment(DiscussionReply comment) {
        // 获取当前登录用户信息
        SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (securityUser == null || securityUser.getUser().getId()== null) {
            throw new RuntimeException("用户未登录或用户信息缺失");
        }
        Long userId = securityUser.getUser().getId(); // 获取用户 ID
        comment.setUserId(userId); // 设置 userId 到帖子对象中

        // 设置其他必要字段
        comment.setCreateTime(LocalDateTime.now());
        comment.setUpdateTime(LocalDateTime.now());
        // 插入数据
        int row = commentsMapper.insert(comment);
        if (row < 1) {
            throw new RuntimeException("发帖失败");
        }
        return comment.getId();
    }

    @Override
    public Boolean deleteComment(Long id) {
        LambdaQueryWrapper<DiscussionReply> lambdaQueryWrapper = Wrappers.lambdaQuery(DiscussionReply.class);
        lambdaQueryWrapper.eq(DiscussionReply::getId, id);

        int rows = commentsMapper.delete(lambdaQueryWrapper);

        if (rows < 1) {
            throw new RuntimeException("评论删除失败");
        }
        return rows > 0;
    }

}
