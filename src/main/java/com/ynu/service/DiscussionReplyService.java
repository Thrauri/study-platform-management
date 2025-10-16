package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.model.entity.DiscussionReply;
import com.ynu.model.vo.DiscussionReplyVO;


public interface DiscussionReplyService {

    IPage<DiscussionReplyVO> getTopComments(Long threadId, Integer currentPage, Integer size);

    IPage<DiscussionReplyVO> getSubComments(Long rootCommentId, Integer currentPage, Integer size);

    Long addComment(DiscussionReply comment);

    Boolean deleteComment(Long id);
}
