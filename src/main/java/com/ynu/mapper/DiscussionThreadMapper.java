package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.DiscussionThread;
import com.ynu.model.vo.DiscussionThreadVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface DiscussionThreadMapper extends BaseMapper<DiscussionThread> {
    /**
     * 获取对应课程的帖子
     *
     * @param courseId 主题ID
     * @param page 起始记录
     * @param size 每页显示条数
     * @return 顶级评论列表
     */
    List<DiscussionThreadVO> getCourseThread(Long courseId, Integer page, Integer size);


    /**
     * 获取“我”的帖子
     *
     * @param userId 主题ID
     * @param page 起始记录
     * @param size 每页显示条数
     * @return 顶级评论列表
     */
    List<DiscussionThreadVO> getMyThread(Long userId, Integer page, Integer size);
}


