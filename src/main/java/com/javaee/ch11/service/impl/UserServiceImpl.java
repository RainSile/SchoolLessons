package com.javaee.ch11.service.impl;

import com.javaee.ch11.common.exceptions.ServiceException;
import com.javaee.ch11.entity.User;
import com.javaee.ch11.mapper.UserMapper;
import com.javaee.ch11.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.javaee.ch11.web.dto.user.UserQueryDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import com.javaee.ch11.web.dto.UserDto;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 系统用户表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-11-21
 */
@Slf4j
@Service
@Transactional
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    /**
    * 添加
    */
    @Override
    public void addUser(UserDto addDto) {
        User user = new User();
        // 业务逻辑

        // 将dto数据复制到${$objName}实体类}
        BeanUtils.copyProperties(addDto, user);
        // 设置默认字段
        user.setStatus(1);
        user.setPassword("123456");

        // 保存对象
        if(!super.save(user)) {
            throw  new ServiceException("系统错误,添加操作失败!")   ;
        }
    }


    /**
    * 复杂条件查询
    */
    @Override
    public List<User> query(UserQueryDto queryDto) {
          // 查询
        List<User> list =this.lambdaQuery()
                .like(StringUtils.isNotBlank(queryDto.getUsername()), User::getUsername, queryDto.getUsername())
                .eq(StringUtils.isNotBlank(queryDto.getEmail()), User::getEmail, queryDto.getEmail())
                .eq(StringUtils.isNotBlank(queryDto.getMobilePhone()), User::getMobilePhone, queryDto.getMobilePhone())
                .eq(Objects.nonNull(queryDto.getStatus()), User::getStatus, queryDto.getStatus())
                .list();
         return list;
    }

    /**
     * 更新
     */
    @Override
    public void updateUser(UserDto updateDto) {
        User user = new User();

         // 将dto转换为实体类
         BeanUtils.copyProperties(updateDto, user);

         // 进行增量更新
        if(!this.updateById(user)){
            throw new ServiceException("系统错误,更新操作失败!");
        }
    }

}
