package com.ynu.mapper.converter;


import com.ynu.model.entity.DiscussionReply;

import com.ynu.model.vo.DiscussionReplyVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface DiscussionReplyConverter {

    DiscussionReplyConverter INSTANCE = Mappers.getMapper(DiscussionReplyConverter.class);

    List<DiscussionReplyVO> toVO(List<DiscussionReply> comments);
}
