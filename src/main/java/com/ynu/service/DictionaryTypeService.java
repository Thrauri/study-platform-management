package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.DictTypePageDTO;
import com.ynu.model.entity.DictionaryItem;
import com.ynu.model.entity.DictionaryType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ynu.model.vo.DictItemVO;

import java.util.List;

/**
* @author nqc233
* @description 针对表【dictionary_type(字典类型)】的数据库操作Service
* @createDate 2024-12-17 09:43:28
*/
public interface DictionaryTypeService extends IService<DictionaryType> {

    DictionaryType findDictItemByCode(String typeCode);

    Long findDictIdByCode(String typeCode);

    IPage<DictionaryType> pageQuery(DictTypePageDTO dictTypePageDTO);

    List<DictionaryType> getAll();

    void delete(Long typeId);
}
