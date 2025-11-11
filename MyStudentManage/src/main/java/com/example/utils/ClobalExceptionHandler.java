package com.example.utils;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 */
@RestControllerAdvice
public class ClobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e) {
        return Result.error("对不起，服务器异常，请稍后重试！");
    }
}
