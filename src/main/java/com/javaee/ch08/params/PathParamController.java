package com.javaee.ch08.params;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/path")
public class PathParamController {

    @GetMapping("/user/{id}/details")
    public String getUserDetails(@PathVariable Integer id) {
        if (id == 100) {
            return "学号:2023030202013, 姓名:林羽祥";
        }
        return "无法获取用户数据";
    }
}
