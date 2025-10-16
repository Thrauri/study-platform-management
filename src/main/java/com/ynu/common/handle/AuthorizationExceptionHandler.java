package com.ynu.common.handle;

import com.alibaba.fastjson.JSON;
import com.ynu.common.utils.Result;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

/**
 * 认证成功(Authentication), 但无权访问时。会执行这个方法
 * 或者SpringSecurity框架捕捉到  AccessDeniedException时，会转出
 */
@Component
public class AuthorizationExceptionHandler implements AccessDeniedHandler {
  private static final Logger logger = LoggerFactory.getLogger(AuthorizationExceptionHandler.class);
  @Override
  public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
    // 记录日志，仅显示异常信息
    logger.error("鉴权异常: {}, 请求URL: {}, HTTP方法: {}", accessDeniedException.getMessage(), request.getRequestURI(), request.getMethod());

    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setStatus(HttpStatus.FORBIDDEN.value());
    PrintWriter writer = response.getWriter();
    Result result = Result.fail().message("无权访问");
    writer.print(JSON.toJSONString(result));
    writer.flush();
    writer.close();
  }
}