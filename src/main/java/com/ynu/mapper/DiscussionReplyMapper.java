package com.ynu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ynu.model.entity.DiscussionReply;
import com.ynu.model.vo.DiscussionReplyVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DiscussionReplyMapper extends BaseMapper<DiscussionReply> {

    /**
     * 获取顶级评论（分页）
     *
     * @param threadId 主题ID
     * @param page 起始记录
     * @param size 每页显示条数
     * @return 顶级评论列表
     */
    List<DiscussionReplyVO> getAllRoot(@Param("threadId") Long threadId, @Param("page") Integer page, @Param("size") Integer size);

    /**
     * 获取子评论（分页）
     *
     * @param rootCommentId 根评论ID
     * @param page 起始记录
     * @param size 每页显示条数
     * @return 子评论列表
     */
    List<DiscussionReplyVO> getChildren(@Param("rootCommentId") Long rootCommentId, @Param("page") Integer page, @Param("size") Integer size);
}