package com.ynu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ynu.common.utils.Result;
import com.ynu.model.dto.UserPageDTO;
import com.ynu.model.entity.User;
import com.ynu.model.dto.UserDTO;
import com.ynu.model.vo.UserInfoVO;
import com.ynu.model.vo.UserVO;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.web.multipart.MultipartFile;

/**
* @author NQC
* @description 针对表【news_user】的数据库操作Service
* @createDate 2024-11-08 10:53:28
*/
public interface UserService extends IService<User> {


    UserVO getUserSimpleInfo();

    Boolean checkUserName(String  username);

    String updateAvatar(MultipartFile file, String type);

    User getUserByName(String username);

    Integer deleteUser();

    UserInfoVO getUserDetail();

    IPage<User> getPageUser(UserPageDTO userPageDTO);
}
