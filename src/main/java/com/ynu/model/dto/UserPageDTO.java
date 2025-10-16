package com.ynu.model.dto;

import lombok.Data;

@Data
public class UserPageDTO {
    private Integer current=1;
    private Integer size=10;
    private String userName;
    private Integer userStatusCode;
}
