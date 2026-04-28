package com.javaee.ch08.validate;


import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Date;

@Data
public class UserDTO {
    @NotNull(message = "ID 不能为空")
    private Long id;

    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 20, message = "用户名长度必须在 3 到 20 之间")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度必须在 6 到 20 之间")
    private String password;

    @Email(message = "邮箱格式不正确")
    private String email;

    @Min(value = 18, message = "年龄不能小于 18")
    private int age;

    @DecimalMin(value = "0.0", message = "余额不能为负数")
    private double balance;

    @Past(message = "注册时间不能晚于当前时间")
    private Date registrationDate;

    @Pattern(regexp = "^(软件工程|计算机科学|人工智能)$", message = "班级必须在指定范围内")
    private String stuClass;

}