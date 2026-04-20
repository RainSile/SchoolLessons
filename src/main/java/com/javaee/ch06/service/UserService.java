package com.javaee.ch06.service;

import com.javaee.ch06.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserService {

    public User getUser(String name) {
        return User.builder()
                .id(1L)
                .name(name)
                .email(name + "@example.com")
                .build();
    }
}
