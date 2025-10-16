package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.utils.Result;
import com.ynu.mapper.DictionaryTypeMapper;
import com.ynu.mapper.converter.DictItemConverter;
import com.ynu.model.entity.DictionaryItem;
import com.ynu.model.vo.DictItemVO;
import com.ynu.service.DictionaryItemService;
import com.ynu.mapper.DictionaryItemMapper;
import com.ynu.service.DictionaryTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author nqc233
* @description 针对表【dictionary_item(字典项)】的数据库操作Service实现
* @createDate 2024-12-17 09:38:59
*/
@Service
public class DictionaryItemServiceImpl extends ServiceImpl<DictionaryItemMapper, DictionaryItem>
    implements DictionaryItemService{

    @Autowired
    private DictionaryItemMapper dictionaryItemMapper;

    @Autowired
    private DictionaryTypeService dictionaryTypeService;

    @Autowired
    DictItemConverter dictItemConverter;

    @Override
    public List<DictItemVO> findDictItems(String typeCode) {
        LambdaQueryWrapper<DictionaryItem> lambdaQueryWrapper = Wrappers.lambdaQuery(DictionaryItem.class);
        lambdaQueryWrapper.eq(DictionaryItem::getDictTypeId, dictionaryTypeService.findDictIdByCode(typeCode));
        List<DictionaryItem> dictionaryItems = dictionaryItemMapper.selectList(lambdaQueryWrapper);
        return dictItemConverter.INSTANCE.toVO(dictionaryItems);
    }

    @Override
    public void delete(Long itemId) {
        dictionaryItemMapper.deleteById(itemId);
    }
}




