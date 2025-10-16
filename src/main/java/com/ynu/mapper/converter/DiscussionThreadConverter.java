package com.ynu.mapper.converter;



import com.ynu.model.vo.DiscussionThreadVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface DiscussionThreadConverter {

    DiscussionThreadConverter INSTANCE = Mappers.getMapper(DiscussionThreadConverter.class);

    List<DiscussionThreadVO> toVO(List<DiscussionThreadVO> posts);
}
