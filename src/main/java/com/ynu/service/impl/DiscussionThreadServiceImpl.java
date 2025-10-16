package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.mapper.DiscussionThreadMapper;
import com.ynu.mapper.UserMapper;
import com.ynu.model.entity.DiscussionThread;
import com.ynu.model.entity.User;
import com.ynu.model.vo.DiscussionThreadVO;
import com.ynu.service.DiscussionThreadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DiscussionThreadServiceImpl extends ServiceImpl<DiscussionThreadMapper, DiscussionThread>
        implements DiscussionThreadService {

    @Autowired
    private DiscussionThreadMapper threadMapper;

    @Autowired
    UserMapper userMapper;


    @Override
    public IPage<DiscussionThreadVO> getCourseThread(Long courseId, Integer currentPage, Integer size) {
        int offset = (currentPage - 1) * size;
        List<DiscussionThreadVO> comments = threadMapper.getCourseThread(courseId, offset, size);
        long total = comments.size(); // 假设后续优化为总条数的查询
        return new Page<DiscussionThreadVO>().setRecords(comments).setTotal(total).setCurrent(currentPage).setSize(size);
    }

    @Override
    public IPage<DiscussionThreadVO> getMyThread(Long userId, Integer currentPage, Integer size) {
        int offset = (currentPage - 1) * size;
        List<DiscussionThreadVO> comments = threadMapper.getMyThread(userId, offset, size);
        long total = comments.size(); // 假设后续优化为总条数的查询
        return new Page<DiscussionThreadVO>().setRecords(comments).setTotal(total).setCurrent(currentPage).setSize(size);
    }

    @Override
    public Long addThread(DiscussionThread posts) {
        // 获取当前登录用户信息
        SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (securityUser == null || securityUser.getUser().getId()== null) {
            throw new RuntimeException("用户未登录或用户信息缺失");
        }

        Long userId = securityUser.getUser().getId(); // 获取用户 ID
        posts.setUserId(userId); // 设置 userId 到帖子对象中

        // 设置其他必要字段
        posts.setCreateTime(LocalDateTime.now());
        posts.setUpdateTime(LocalDateTime.now());
        posts.setThreadTypeCode("1");

        // 插入数据
        int row = threadMapper.insert(posts);
        if (row < 1) {
            throw new RuntimeException("发帖失败");
        }

        return posts.getId();
    }


    @Override
    public Long addNotice(DiscussionThread notice) {
        notice.setCreateTime(LocalDateTime.now()); // 设置创建时间
        notice.setUpdateTime(LocalDateTime.now());
        notice.setThreadTypeCode("2");
        int row = threadMapper.insert(notice);
        if (row < 1) {
            throw new RuntimeException("公告发布失败");
        }
        return notice.getId();
    }

    @Override
    public Boolean deleteThread(Long id) {
        LambdaQueryWrapper<DiscussionThread> lambdaQueryWrapper = Wrappers.lambdaQuery(DiscussionThread.class);
        lambdaQueryWrapper.eq(DiscussionThread::getId, id);

        int rows = threadMapper.delete(lambdaQueryWrapper);

        if (rows < 1) {
            throw new RuntimeException("删除失败");
        }
        return rows > 0;
    }
}
