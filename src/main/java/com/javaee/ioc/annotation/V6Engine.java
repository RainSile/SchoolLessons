package com.javaee.ioc.annotation;

import org.springframework.stereotype.Component;

@Component
public class V6Engine implements Engine{
    @Override
    public void run() {
        System.out.println("Engine running...");
    }
}
