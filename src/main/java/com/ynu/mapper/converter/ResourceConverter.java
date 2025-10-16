package com.ynu.mapper.converter;

import com.ynu.model.entity.Resource;
import com.ynu.model.vo.ResourceVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ResourceConverter {
    ResourceConverter INSTANCE = Mappers.getMapper(ResourceConverter.class);

    List<ResourceVO> toVO(List<Resource> resources);
}
