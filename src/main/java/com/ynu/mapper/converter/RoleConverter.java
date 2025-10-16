package com.ynu.mapper.converter;

import com.ynu.model.entity.Role;
import com.ynu.model.vo.RolesVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface RoleConverter {
	RoleConverter INSTANCE = Mappers.getMapper(RoleConverter.class);

	List<RolesVO> toVO(List<Role> roles);
}
