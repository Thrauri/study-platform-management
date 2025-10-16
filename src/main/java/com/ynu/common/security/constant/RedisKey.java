package com.ynu.common.security.constant;

/**
 * 该类就是将原本普通的token加上一个前缀，感觉上没什么用
 */
public class RedisKey {
    // 定义存储认证 token 的 Redis 键前缀
    public static final String AUTH_TOKEN_KEY = "auth_token_key:%s";  // %s 用于动态替换token
}
