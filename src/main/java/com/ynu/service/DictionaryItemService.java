package com.ynu.service;

import com.ynu.common.utils.Result;
import com.ynu.model.entity.DictionaryItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ynu.model.vo.DictItemVO;

import java.util.List;

/**
* @author nqc233
* @description 针对表【dictionary_item(字典项)】的数据库操作Service
* @createDate 2024-12-17 09:38:59
*/
public interface DictionaryItemService extends IService<DictionaryItem> {

	List<DictItemVO> findDictItems(String typeCode);

    void delete(Long itemId);
}
