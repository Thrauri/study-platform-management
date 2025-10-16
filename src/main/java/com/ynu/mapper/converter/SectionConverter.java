package com.ynu.mapper.converter;

import com.ynu.model.entity.Section;
import com.ynu.model.vo.SectionVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SectionConverter {
    SectionConverter INSTANCE = Mappers.getMapper(SectionConverter.class);

    List<SectionVO> toVO(List<Section> sections);
}
