package com.ynu.mapper.converter;

import com.ynu.model.entity.User;
import com.ynu.model.dto.UserDTO;
import com.ynu.model.vo.UserInfoVO;
import com.ynu.model.vo.UserVO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserConverter {
    UserConverter INSTANCE = Mappers.getMapper(UserConverter.class);

    User toEntity(UserDTO userDTO);

    UserDTO toDTO(User user);

    UserVO toVO(User user);

    UserInfoVO toUserInfoVO(User user);
}