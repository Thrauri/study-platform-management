package com.ynu.common.security.service;

import com.ynu.common.utils.Result;
import com.ynu.model.dto.UserDTO;

public interface AuthService {
    Result login(String username, String password);
    Result register(UserDTO userDTO);

    Result logout();

    Result loginByEmail(String email, String password);
}
