package com.ynu.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ynu.model.entity.DictionaryType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author nqc233
* @description 针对表【dictionary_type(字典类型)】的数据库操作Mapper
* @createDate 2024-12-17 09:43:28
* @Entity com.ynu.model.entity.DictionaryType
*/
public interface DictionaryTypeMapper extends BaseMapper<DictionaryType> {

    DictionaryType findDictItemByCode(String typeCode);

    IPage<DictionaryType> selectPage(Page<DictionaryType> page, LambdaQueryWrapper<DictionaryType> lambdaQueryWrapper);

    List<DictionaryType> selectAll();
}




