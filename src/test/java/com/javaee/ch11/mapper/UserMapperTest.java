package com.javaee.ch11.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.javaee.ch11.entity.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@SpringBootTest
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testInsertUser() {
        // 创建一个用户对象
        User user = User.builder()
                .username("testUser")
                .password("123456")
                .email("test@example.com")
                .build();

        // 调用插入方法
        int result = userMapper.insert(user);

            // 验证插入结果是否为 1
        assertEquals(1, result);
        System.out.println("插入成功,用户id:" + user.getUserId());
    }

    @Test
    public void testSelectUserById() {
        // 模拟的用户 ID
        Long userId = 1L;

        // 调用查询方法
        User user = userMapper.selectById(userId);

        // 验证查询结果是否正确
        assertEquals(user.getUserId(), userId);
        System.out.println("查询成功,用户 :" + user);
    }

    @Test
    public void testUpdateById() {
        // 模拟用户对象
        System.out.println(userMapper.selectById(1L).getUsername());

        User newUser = User.builder()
                .userId(1L)
                .username("testUser")
                .build();

        // 调用更新方法
        int result = userMapper.updateById(newUser);

        // 验证更新结果
        assertEquals(1, result);
        assertEquals("testUser", userMapper.selectById(1L).getUsername());
    }

    @Test
    public void testDeleteById() {
        // 模拟主键 ID
        Long userId = 27L;
        // 调用删除方法
        int result = userMapper.deleteById(userId);
        // 验证删除结果
        assertEquals(1, result);
    }

    @Test
    public void testListAll(){
        List<User> result = userMapper.selectList(null);
        System.out.println("查询成功,用户数:"+ result.size());
        result.forEach(System.out ::println);
    }

    @Test
    public void testSelectUsersByStatus() {
        // 模拟的用户状态
        Integer status = 1;

        // 创建查询条件包装器
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);

        // 调用查询方法
        List<User> result = userMapper.selectList(queryWrapper);

        // 验证查询结果的大小是否正确
        assertEquals(5, result.size());
    }
}