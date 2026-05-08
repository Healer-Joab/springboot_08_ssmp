package com.itheima.controller.utils;


import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProjectExceptionAdvice {

    @ExceptionHandler
    public Return doException(Exception ex){
        ex.printStackTrace();
        return new Return(false,"服务器异常，请稍后再试！");
    }
}
