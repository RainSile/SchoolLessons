package com.javaee.ch08.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ResultVo<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer code;
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    public static ResultVo<String> ok() {
        return new ResultVo<>(GlobalCodeEnum.SUCCESS_000.getCode(), GlobalCodeEnum.SUCCESS_000.getDescription(), null);
    }

    public static <T> ResultVo<T> ok(T data) {
        return new ResultVo<>(GlobalCodeEnum.SUCCESS_000.getCode(), GlobalCodeEnum.SUCCESS_000.getDescription(), data);
    }

    public static ResultVo<String> fail() {
        return new ResultVo<>(
                GlobalCodeEnum.INTERNAL_SERVER_ERROR.getCode(),
                GlobalCodeEnum.INTERNAL_SERVER_ERROR.getDescription(),
                null
        );
    }

    public static <T> ResultVo<T> fail(T data) {
        return new ResultVo<>(
                GlobalCodeEnum.INTERNAL_SERVER_ERROR.getCode(),
                GlobalCodeEnum.INTERNAL_SERVER_ERROR.getDescription(),
                data
        );
    }

    public static <T> ResultVo<T> systemException(GlobalCodeEnum globalCodeEnum, T data) {
        return new ResultVo<>(globalCodeEnum.getCode(), globalCodeEnum.getDescription(), data);
    }
}
