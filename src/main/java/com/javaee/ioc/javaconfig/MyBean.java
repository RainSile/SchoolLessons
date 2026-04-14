package com.javaee.ioc.javaconfig;

import org.springframework.stereotype.Component;

/**
 * description:
 *
 * @author: hevean
 * @date: 2022/03/20
 */
@Component
public class MyBean {
    public  void say(){
        System.out.println("This is myBean");
    }
}
