package com.ynu.mapper.converter;

import com.ynu.model.entity.Permission;
import com.ynu.model.vo.PermissionVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PermissionConverter {
	PermissionConverter INSTANCE = Mappers.getMapper(PermissionConverter.class);

	List<PermissionVO> toVO(List<Permission> permissions);
}
