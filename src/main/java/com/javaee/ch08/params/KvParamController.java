package com.javaee.ch08.params;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kv")
public class KvParamController {

    @GetMapping("/users")
    public String filterUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) Integer age,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "1") Integer current
    ) {
        return String.format("username=%s, age=%s, size=%d, current=%d", username, age, size, current);
    }
}
