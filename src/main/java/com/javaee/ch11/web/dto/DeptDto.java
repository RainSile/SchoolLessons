package com.javaee.ch11.web.dto;

import lombok.Data;

@Data
public class DeptDto {
    private Long id;
    private String name;
    private String manager;
}
