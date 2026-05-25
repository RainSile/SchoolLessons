package com.javaee.ch11.mapper;

import com.javaee.ch11.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统用户表 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-11-21
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
