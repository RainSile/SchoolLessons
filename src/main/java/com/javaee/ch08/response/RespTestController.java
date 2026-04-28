package com.javaee.ch08.response;

import com.javaee.ch08.params.entity.UserDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resp")
public class RespTestController {

    @GetMapping("/user/{id}")
    public ResultVo<UserDTO> getUser(@PathVariable int id) {
        if (id > 0) {
            UserDTO user = new UserDTO();
            user.setName("陈芳彤");
            user.setAge(23);
            user.setEmail("chenfangtong@example.com");
            user.setStudentId("20210002");
            return ResultVo.ok(user);
        }
        return ResultVo.fail(null);
    }
}