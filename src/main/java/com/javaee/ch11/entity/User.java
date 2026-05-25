package com.javaee.ch11.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * <p>
 * 系统用户表
 * </p>
 *
 * @author author
 * @since 2025-11-21
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("sys_user")
public class User {

    /**
     * 用户ID
     */
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    private String password;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 手机号
     */
    private String mobilePhone;

    /**
     * 备注
     */
    private String remark;

    /**
     * 用户状态：1=启用，0=禁用
     */
    private Integer status;
}
