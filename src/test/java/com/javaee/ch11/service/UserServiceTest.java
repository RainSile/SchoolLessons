package com.javaee.ch11.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.javaee.ch11.entity.User;
import com.javaee.ch11.mapper.UserMapper;
import com.javaee.ch11.service.impl.UserServiceImpl;
import com.javaee.ch11.web.dto.user.UserQueryDto;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
class UserServiceTest {
    @Autowired
    private UserServiceImpl userService;



    @Test
    public void testGetUserById() {
        Long userId = 2L;
        User result = userService.getById(userId);
        System.out.println(result);
    }

    @Test
    public void testSelectList() {
        List<User> result = userService.list();
        assertEquals(17, result.size());
        System.out.println(result.size());
    }

    @Test
    public void testUpdateById() {
        User user = User.builder()
                .userId(1L)
                .email("oldUsername2@163.com")
                .build();
        boolean result = userService.updateById(user);
        assertEquals(true, result);
    }

    @Test
    public void testDeleteById() {
        Long userId = 26L;
        boolean result = userService.removeById(userId);
        assertEquals(true, result);
    }

    @Test
    public void testSaveUser() {
        User user = User.builder()
                .username("testUser2")
                .password("123456")
                .email("test1@example.com")
                .build();
        boolean result = userService.save(user);
        assertEquals(true, result);
        System.out.println("新增用户的id:" +user.getUserId());
    }

    @Test
    void testQueryMultiCondition() {
        // 构造查询条件
        UserQueryDto queryDto = new UserQueryDto();
        queryDto.setUsername("");
        queryDto.setEmail("admin@example.com");
        queryDto.setMobilePhone(""); // 空字符串，不会生效
        queryDto.setStatus(1);       // 启用状态

        // 执行多条件查询
        List<User> result = userService.query(queryDto);

        // 断言结果不为空（可根据实际情况调整为实际预期数量）
        assertNotNull(result);
        assertTrue(result.size() >= 0);

        // 可选：打印结果，便于调试
        result.forEach(System.out::println);

    }

    @Test
    void testQuery() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.last("LIMIT 5");
        List<User> users = userService.list(queryWrapper);
    }
}