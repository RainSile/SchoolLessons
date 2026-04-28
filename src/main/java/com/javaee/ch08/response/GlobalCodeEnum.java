package com.javaee.ch08.response;

import lombok.Getter;

@Getter
public enum GlobalCodeEnum {
    SUCCESS_000(200, "操作成功"),
    FAIL_9996(996, "HTTP 请求方法错误"),
    FAIL_9997(997, "参数校验错误"),
    FAIL_9998(998, "参数类型转换错误"),
    CODE_FAIL(399, "校验码校验失败"),
    INTERNAL_SERVER_ERROR(500, "服务器内部异常"),
    UNAUTHORIZED(403, "没有相应权限，无法访问系统资源"),
    SERVICE_ERROR(503, "系统服务层异常"),
    LOGIN_ERROR(1199, "用户身份验证失败"),
    DATA_DUPLICATE(1999, "数据重复");

    private final Integer code;
    private final String description;

    GlobalCodeEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static GlobalCodeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (GlobalCodeEnum value : GlobalCodeEnum.values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}
