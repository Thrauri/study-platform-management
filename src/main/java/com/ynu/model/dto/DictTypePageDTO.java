package com.ynu.model.dto;

import lombok.Data;

@Data
public class DictTypePageDTO {
    private Integer current=1;
    private Integer size=10;
    private String typeName;
}
