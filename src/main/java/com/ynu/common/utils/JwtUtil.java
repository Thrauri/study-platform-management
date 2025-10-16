package com.ynu.common.utils;


import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.exception.JwtAuthenticationException;
import io.jsonwebtoken.*;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;

public class JwtUtil {
    /**
     * 加密算法
     */
    public static final String SIGN_ALGORITHMS = "HS256";

    /**
     * 需要拦截的请求头信息，要么Authorization 要么 token
     */
    public static final String TOKEN_HEADER="Authorization";
    /**
     * 有效期
     */
    public static final Long JWT_EXPIRE_TIME=60 * 60 * 24 * 1000L; // 24h
    /**
     * jwt key
     */
    public static final String JWT_KEY="nongquanchun";
    /**
     * 获取token
     * @param id 唯一标识(盐值)我选邮箱
     * @param subject
     * @param expire
     * @return
     */
    public static String createToken(String id, String subject, Long expire) {
        JwtBuilder builder = getJwtBuilder(subject, expire, id);
        return builder.compact();
    }

    /**
     * 解析token
     * @param token
     * @return
     */
    public static Claims parseToken(String token) {
    try {
        SecretKey secretKey = generalKey();
        Claims body = Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
        return body;
    } catch (JwtException e) {
        // 如果解析失败（如签名验证失败或过期），抛出异常
        throw new JwtAuthenticationException( "token解析失败(非法token)！");
    }
}


    public static boolean isTokenExpired(String token) {
        Claims claims = parseToken(token);
        Date expiration = claims.getExpiration();
        return expiration.before(new Date());
    }

    public static boolean isTokenValid(String token) {
        try {
            // 解析token并检查是否过期
            return !isTokenExpired(token);
        } catch (RuntimeException e) {
            // 如果解析过程中出现异常，视为无效
            return false;
        }
    }

    private static JwtBuilder getJwtBuilder(String subject, Long expire, String uuid) {
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;
        SecretKey secretKey = generalKey();
        Date date = new Date();
        if (expire == null) {
            expire = JWT_EXPIRE_TIME;
        }
        if (uuid == null) {
            uuid = getUUID();
        }
        Long expireTime = date.getTime() + expire;
        Date expireDate = new Date(expireTime);
        JwtBuilder builder = Jwts.builder()
                .setId(uuid) // 唯一标识
                .setSubject(subject) // 签名数据/主题
                .setIssuer(JWT_KEY) // 签发者
                .setIssuedAt(date) // 签发时间
                .signWith(signatureAlgorithm, secretKey) // 签名算法 + 秘钥
                .setExpiration(expireDate); // 过期时间
        return builder;
    }

    public static String getUUID() {
        return UUID.randomUUID().toString();
    }

    // 生成秘钥
    public static SecretKey generalKey() {
        byte[] encodeKey = Base64.getDecoder().decode(JWT_KEY);
        SecretKey secretKey = new SecretKeySpec(encodeKey, 0, encodeKey.length, SIGN_ALGORITHMS);
        return secretKey;
    }
}

