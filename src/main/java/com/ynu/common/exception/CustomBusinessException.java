package com.ynu.common.exception;

public class CustomBusinessException extends RuntimeException {
    private Integer code;
    public CustomBusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    public Integer getCode() {
        return code;
    }
}
