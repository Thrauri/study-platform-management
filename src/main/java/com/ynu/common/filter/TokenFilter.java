package com.ynu.common.filter;

import com.alibaba.fastjson.JSON;
import com.ynu.common.exception.JwtAuthenticationException;
import com.ynu.common.security.config.DemoConfig;
import com.ynu.common.security.constant.RedisKey;
import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.common.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.CollectionUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * TODO
 *
 * @Description:
 * 这段代码是一个自定义的 Spring Security 过滤器的实现，
 * 主要用于拦截 HTTP 请求并进行基于 JWT Token 的认证。
 * 代码中涉及的逻辑包括：
    获取请求中的 JWT Token；
    判断请求是否需要过滤；
    解析 JWT Token，并验证其合法性；
    检查 Redis 中是否存在有效的 Token；
    如果 Token 合法，设置安全上下文；
    如果 Token 不合法，则返回错误响应。
 * @Date 2023/7/2 19:51
 **/
@Component
public class TokenFilter extends OncePerRequestFilter {
    private Logger log = LoggerFactory.getLogger(getClass());
    private AntPathMatcher pathMatcher = new AntPathMatcher();

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private DemoConfig.Security security;

    @Autowired
    private AuthenticationEntryPoint authenticationEntryPoint; // 注入 AuthenticationEntryPoint

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            if (isFilterRequest(request)) {
                filterChain.doFilter(request, response);
                return;
            }

            String authorizationHeader = request.getHeader(JwtUtil.TOKEN_HEADER);
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                String token = authorizationHeader.substring(7);
                log.info("intercept " + request.getRequestURI());

                Claims claims = JwtUtil.parseToken(token);
                String username = claims.getSubject();
                String cache = (String) redisTemplate.opsForValue().get(String.format(RedisKey.AUTH_TOKEN_KEY, username));

                if (cache == null) {
                    SecurityContextHolder.clearContext();
                    log.warn("Redis 中未找到 Token，可能已过期或无效, 用户: {}", username);
                    // 调用 AuthenticationEntryPoint
                    authenticationEntryPoint.commence(request, response, new AuthenticationException("Token 已失效，请重新登录") {});
                    return;
                }

                if (username.startsWith("sys_")){
                    SecuritySysUser securitySysUser = JSON.parseObject(cache, SecuritySysUser.class);
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(securitySysUser, null, securitySysUser.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
                else {
                    SecurityUser securityUser = JSON.parseObject(cache, SecurityUser.class);
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(securityUser, null, securityUser.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }

                filterChain.doFilter(request, response);
            } else {
                log.warn("Token 缺失或格式错误, 请求路径: {}", request.getRequestURI());
                // 调用 AuthenticationEntryPoint
                authenticationEntryPoint.commence(request, response, new AuthenticationException("Token 缺失或格式错误") {});
            }
        } catch (JwtAuthenticationException e) {
            log.error("Token 解析失败: {}, 请求路径: {}", e.getMessage(), request.getRequestURI());
            authenticationEntryPoint.commence(request, response, e);
        }
    }

    private boolean isFilterRequest(HttpServletRequest request) {
        String filterPath = request.getRequestURI();
        List<String> permitAllPathList = security.getPermitAllPath();
        if (CollectionUtils.isEmpty(permitAllPathList)) {
            return false;
        }
        return permitAllPathList.stream().anyMatch(path -> pathMatcher.match(path, filterPath));
    }
}
