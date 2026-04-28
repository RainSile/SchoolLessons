package com.javaee.ch08.exceptions;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exception")
public class ExceptionDemoController {
    @DeleteMapping("/book/{id}")
    public String deleteBook(@PathVariable int id) {
        if (id <= 0) {
            throw new ServiceException("图书 ID:" + id + " 无效");
        }
        return "图书信息：" + id;
    }
}


