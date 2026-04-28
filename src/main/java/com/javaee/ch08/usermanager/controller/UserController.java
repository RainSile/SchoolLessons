package com.javaee.ch08.usermanager.controller;

import com.javaee.ch08.exceptions.ServiceException;
import com.javaee.ch08.response.ResultVo;
import com.javaee.ch08.usermanager.dao.UserDao;
import com.javaee.ch08.usermanager.entity.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserDao userDao;

    public UserController(UserDao userDao) {
        this.userDao = userDao;
    }

    @GetMapping("/{id}")
    public ResultVo<User> getUserById(@PathVariable Long id) {
        User user = userDao.getEntityById(id);
        if (user == null) {
            throw new ServiceException("用户不存在");
        }
        return ResultVo.ok(user);
    }

    @PostMapping("/")
    public ResultVo<User> createUser(@Valid @RequestBody User user) {
        userDao.addEntity(user);
        if (user.getId() == null) {
            throw new ServiceException("新增用户失败");
        }
        return ResultVo.ok(user);
    }

    @PutMapping("/")
    public ResultVo<User> updateUser(@Valid @RequestBody User user) {
        if (user.getId() == null) {
            throw new ServiceException("更新用户时ID不能为空");
        }
        boolean updated = userDao.updateEntity(user);
        if (!updated) {
            throw new ServiceException("更新用户失败，用户不存在");
        }
        return ResultVo.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResultVo<String> deleteUser(@PathVariable Long id) {
        boolean deleted = userDao.deleteEntityById(id);
        if (!deleted) {
            throw new ServiceException("删除用户失败，用户不存在");
        }
        return ResultVo.ok("删除成功");
    }

    @GetMapping("/")
    public ResultVo<Object> getAllUsers() {
        return ResultVo.ok(userDao.getAllEntities());
    }
}
