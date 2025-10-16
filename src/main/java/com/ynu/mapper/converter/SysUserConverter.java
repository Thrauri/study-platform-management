package com.ynu.mapper.converter;

import com.ynu.model.dto.SysUserDTO;
import com.ynu.model.entity.SysUser;
import com.ynu.model.vo.SysUserVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SysUserConverter {
	SysUserConverter INSTANCE = Mappers.getMapper(SysUserConverter.class);

	SysUserVO toVO(SysUser user);

	SysUser toEntity(SysUserDTO userDto);
}
