package com.javaee.ch06.controller;

import com.javaee.ch06.config.AppConfig;
import com.javaee.ch06.config.FileUploadConfig;
import com.javaee.ch06.config.GlobalConfig;
import com.javaee.ch06.entity.User;
import com.javaee.ch06.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
@Slf4j
public class RestfulController {

    private final UserService userService;
    private final FileUploadConfig fileUploadConfig;
    private final AppConfig appConfig;
    private final GlobalConfig globalConfig;

    @PostMapping("/test2")
    public User test2(@RequestParam(defaultValue = "wangming") String name) {
        log.info("handle /test2, name={}", name);
        return userService.getUser(name);
    }

    @GetMapping("/uploadPath")
    public String uploadPath() {
        log.info("handle /uploadPath");
        return fileUploadConfig.getBasePath();
    }

    @GetMapping("/app")
    public AppConfig app() {
        log.info("handle /app");
        return appConfig;
    }

    @GetMapping("/global")
    public GlobalConfig global() {
        log.info("handle /global");
        return globalConfig;
    }
}
