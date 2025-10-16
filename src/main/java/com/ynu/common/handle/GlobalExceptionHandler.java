package com.ynu.common.handle;

import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;


/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
     /**
     * 捕获所有未处理的异常
     */
    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        // 可以在这里记录日志，方便问题排查
        logger.error("系统异常：", e);
        e.printStackTrace();
        return Result.fail().message("服务器内部错误，请联系管理员！");
    }

    /**
     * 捕获自定义运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<?> handleRuntimeException(RuntimeException e, HttpServletRequest request) {

        logger.error("运行时异常: {}, 请求URL: {}, HTTP方法: {}", e.getMessage(), request.getRequestURI(), request.getMethod());
        return Result.fail().message("错误: " + e.getMessage());
    }

    /**
     * 处理业务自定义异常
     * 假设你有一个 CustomBusinessException 用于业务逻辑出错的场景
     */
    @ExceptionHandler(CustomBusinessException.class)
    public Result<?> handleBusinessException(CustomBusinessException ex, HttpServletRequest request) {
        logger.error("业务处理异常：{}, 请求URL: {}, HTTP方法: {}", ex.getMessage(), request.getRequestURI(), request.getMethod());
        // ex 中可能包含自定义的错误码和提示信息
        return Result.fail(ex.getCode(), ex.getMessage());
    }

    /**
     * 处理参数校验失败异常（如 @Valid、@Validated 校验失败）
     * MethodArgumentNotValidException 通常是针对 @RequestBody DTO 校验失败的情况
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        String errorMessage = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return Result.fail().message("参数校验失败：" + errorMessage);
    }

    /**
     * 处理单个参数校验失败（如 @RequestParam 校验失败会抛出 ConstraintViolationException）
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<?> handleConstraintViolationException(ConstraintViolationException ex) {
        // 取出具体的错误信息
        String errorMessage = ex.getConstraintViolations().iterator().next().getMessage();
        return Result.fail().message("参数不合法：" + errorMessage);
    }


    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public Result handleMaxUploadSizeExceeded(MaxUploadSizeExceededException ex) {
        return Result.fail().message("上传文件大小超过限制，请确保文件小于5MB！");
    }

}
