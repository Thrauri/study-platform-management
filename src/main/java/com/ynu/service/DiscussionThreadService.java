package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.model.entity.DiscussionThread;
import com.ynu.model.vo.DiscussionThreadVO;


public interface DiscussionThreadService {

    IPage<DiscussionThreadVO> getCourseThread(Long courseId, Integer currentPage, Integer size);

    IPage<DiscussionThreadVO> getMyThread(Long userId, Integer currentPage, Integer size);

    Long addThread(DiscussionThread thread);

    Long addNotice(DiscussionThread notice);

    Boolean deleteThread(Long id);
}
