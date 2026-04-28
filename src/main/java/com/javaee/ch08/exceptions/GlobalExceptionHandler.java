package com.javaee.ch08.exceptions;

import com.javaee.ch08.response.GlobalCodeEnum;
import com.javaee.ch08.response.ResultVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public ResultVo<?> handleServiceException(ServiceException e) {
        log.error("业务层异常:{}", e.getMessage(), e);
        return ResultVo.systemException(GlobalCodeEnum.SERVICE_ERROR, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResultVo<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<String> errorMessage = e.getBindingResult().getFieldErrors().stream()
                .map(s -> s.getField() + ":" + s.getDefaultMessage())
                .collect(Collectors.toList());
        return ResultVo.systemException(GlobalCodeEnum.FAIL_9997, errorMessage);
    }

    @ExceptionHandler(BindException.class)
    public ResultVo<?> handleBindExceptionException(BindException e) {
        log.error("参数校验异常:{}", e.getMessage(), e);
        List<String> errorMessage = e.getBindingResult().getFieldErrors().stream()
                .map(s -> s.getField() + ":" + s.getDefaultMessage())
                .collect(Collectors.toList());
        return ResultVo.systemException(GlobalCodeEnum.FAIL_9997, errorMessage);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResultVo<?> handleMethodNotSupportExceptionException(HttpRequestMethodNotSupportedException e) {
        String errorMessage = "此接口不支持" + e.getMethod();
        return ResultVo.systemException(GlobalCodeEnum.FAIL_9996, errorMessage);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResultVo<?> handleAccessDeniedException(Exception e) {
        log.error("权限异常:{}", e.getMessage(), e);
        return ResultVo.systemException(GlobalCodeEnum.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResultVo<?> handleMethodArgumentTypeMismatchExceptionException(MethodArgumentTypeMismatchException e) {
        log.error("非法参数错误:{}", e.getMessage(), e);
        return ResultVo.systemException(GlobalCodeEnum.FAIL_9998, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResultVo<?> handleDefaultException(Exception e) {
        log.error("系统错误:{}", e.getMessage(), e);
        return ResultVo.systemException(GlobalCodeEnum.INTERNAL_SERVER_ERROR, e.getMessage());
    }
}