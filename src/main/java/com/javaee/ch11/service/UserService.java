package com.javaee.ch11.service;

import com.javaee.ch11.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.javaee.ch11.web.dto.UserDto;
import com.javaee.ch11.web.dto.user.UserQueryDto;

import java.util.List;

/**
 * <p>
 * 系统用户表 服务类
 * </p>
 *
 * @author author
 * @since 2025-11-21
 */
public interface UserService extends IService<User> {
    /**
     * 添加
     */
    public void addUser(UserDto addDto);

    /**
     * 更新对象
     */
    public void updateUser(UserDto updateDto);

    /**
     * 复杂条件查询,包含分页信息
     * @param queryDto
     * @return
     */
    List<User> query(UserQueryDto queryDto);
}
