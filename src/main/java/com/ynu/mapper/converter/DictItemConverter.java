package com.ynu.mapper.converter;

import com.ynu.model.entity.DictionaryItem;
import com.ynu.model.vo.DictItemVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DictItemConverter {
	DictItemConverter INSTANCE = Mappers.getMapper(DictItemConverter.class);
	// 显式指定映射规则
    @Mapping(source = "itemCode", target = "itemCode")
    @Mapping(source = "itemName", target = "itemName")
    @Mapping(source = "sortOrder", target = "sortOrder")
    @Mapping(source = "parentItemId", target = "parentItemId")
    @Mapping(source = "id", target = "id") // 确保 id 字段正确映射
	List<DictItemVO> toVO(List<DictionaryItem> dictionaryItems);
}
