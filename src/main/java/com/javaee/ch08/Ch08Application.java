package com.javaee.ch08;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class Ch08Application {

    public static void main(String[] args) {
        SpringApplication.run(Ch08Application.class, args);
        for (int i = 0 ; i < 100 ; i++) {
            log.warn("注意修改学号和名字！！！！！ PathParamController 17行");
            log.warn("实验报告最后一题全局异常处理器用ai生成流程，别漏了");
        }
    }

}
