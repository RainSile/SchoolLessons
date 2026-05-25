package com.javaee.ch11.common.base;

public class BaseEntity {
    // 实体类的唯一标识符
    private Long id;

    // 获取实体类的唯一标识符
    public Long getId() {
        return id;
    }

    // 设置实体类的唯一标识符
    public void setId(Long id) {
        this.id = id;
    }
}
