package com.example.demo.exception;

import com.example.demo.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * 拦截所有RestController的异常，返回统一格式JSON
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理算术异常：如 1/0
    @ExceptionHandler(ArithmeticException.class)
    public Result<Object> handleArithmeticException(ArithmeticException e) {
        // 打印异常堆栈，方便后端排查
        e.printStackTrace();
        return Result.error("算术异常：" + e.getMessage());
    }

    // 处理全局异常：所有未被单独拦截的异常，统一处理
    @ExceptionHandler(Exception.class)
    public Result<Object> handleGlobalException(Exception e) {
        e.printStackTrace();
        return Result.error(500, "系统异常，请联系管理员：" + e.getMessage());
    }
}