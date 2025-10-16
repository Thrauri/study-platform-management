package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.DictTypePageDTO;
import com.ynu.model.entity.DictionaryItem;
import com.ynu.model.entity.DictionaryType;
import com.ynu.model.entity.SysLog;
import com.ynu.model.vo.DictItemVO;
import com.ynu.service.DictionaryTypeService;
import com.ynu.mapper.DictionaryTypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author nqc233
* @description 针对表【dictionary_type(字典类型)】的数据库操作Service实现
* @createDate 2024-12-17 09:43:28
*/
@Service
public class DictionaryTypeServiceImpl extends ServiceImpl<DictionaryTypeMapper, DictionaryType>
    implements DictionaryTypeService{

    @Autowired
    private DictionaryTypeMapper dictionaryTypeMapper;

    @Override
    public DictionaryType findDictItemByCode(String typeCode) {
        DictionaryType dictionaryType = dictionaryTypeMapper.findDictItemByCode(typeCode);
        return dictionaryType;
    }

    @Override
    public Long findDictIdByCode(String typeCode) {
        LambdaQueryWrapper<DictionaryType> lambdaQueryWrapper = Wrappers.lambdaQuery(DictionaryType.class);
        lambdaQueryWrapper.eq(DictionaryType::getTypeCode, typeCode);
        return dictionaryTypeMapper.selectOne(lambdaQueryWrapper).getId();
    }

    @Override
    public IPage<DictionaryType> pageQuery(DictTypePageDTO dictTypePageDTO) {
        return null;
    }


    @Override
    public List<DictionaryType> getAll() {
        List<DictionaryType>dictionaryTypeList=dictionaryTypeMapper.selectAll();
        return  dictionaryTypeList;
    }

    @Override
    public void delete(Long typeId) {
        dictionaryTypeMapper.deleteById(typeId);
    }
}




