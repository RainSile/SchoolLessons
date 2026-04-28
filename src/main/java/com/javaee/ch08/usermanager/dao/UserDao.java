package com.javaee.ch08.usermanager.dao;

import com.javaee.ch08.library.common.GenericDao;
import com.javaee.ch08.usermanager.entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao extends GenericDao<User> {

    @PostConstruct
    public void init() {
        for (int i = 1; i <= 10; i++) {
            User user = User.builder()
                    .username(String.format("user%02dxx", i))
                    .email(String.format("user%02d@example.com", i))
                    .password(String.format("Pass%04d!", 1000 + i))
                    .phone("1380000000" + i)
                    .build();
            addEntity(user);
        }
    }
}
