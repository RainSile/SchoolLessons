package com.javaee.ch08.params;

import com.javaee.ch08.params.entity.ProductDTO;
import com.javaee.ch08.params.entity.UserDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/json")
public class JsonParamController {

    @PostMapping("/user")
    public UserDTO receiveUser(@RequestBody UserDTO user) {
        return user;
    }

    @PostMapping("/user/map")
    public Map<String, Object> receiveUserMap(@RequestBody Map<String, Object> userMap) {
        return userMap;
    }

    @PostMapping("/product")
    public ProductDTO receiveProduct(@RequestBody ProductDTO product) {
        return product;
    }
}
