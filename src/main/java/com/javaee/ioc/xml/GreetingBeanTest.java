package com.javaee.ioc.xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class GreetingBeanTest {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");
        Robot robot = context.getBean("robot", Robot.class);

        System.out.println("Injected greeting type: " + robot.getGreeting().getClass().getSimpleName());
        System.out.println("Is CantoneseGreeting: " + (robot.getGreeting() instanceof CantoneseGreeting));
        robot.sayHello();
    }
}
