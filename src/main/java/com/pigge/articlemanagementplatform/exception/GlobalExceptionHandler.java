package com.pigge.articlemanagementplatform.exception;

import com.pigge.articlemanagementplatform.constant.HttpStatus;
import com.pigge.articlemanagementplatform.entity.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
//        这个错误打印给控制台
        e.printStackTrace();
//        这个返回给用户
        return Result.error(HttpStatus.BAD_REQUEST, StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "操作失败");
    }
}
