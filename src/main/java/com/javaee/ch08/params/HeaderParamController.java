package com.javaee.ch08.params;


import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/")
public class HeaderParamController {
    @GetMapping("/headers")
    public String getHeaders(@RequestHeader("User-Agent") String userAgent,
                             @RequestHeader("Accept-Language") String language) {
        return "User-Agent: " + userAgent + "; Accept-Language: " + language;
    }

    @GetMapping("/all-headers")
    public Map<String, String> getAllHeaders(@RequestHeader Map<String, String> headers) {
        return headers;
    }
}


