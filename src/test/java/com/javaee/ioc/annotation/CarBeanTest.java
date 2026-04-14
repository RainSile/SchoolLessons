package com.javaee.ioc.annotation;

import org.junit.Assert;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class CarBeanTest {

    @Test
    public void testCarEngineInjection() {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.javaee.ioc.annotation");
        try {
            Car car = context.getBean(Car.class);

            Assert.assertNotNull("Car bean 成功创建", car);
            Assert.assertNotNull("Engine 成功注入", car.engine);
            Assert.assertTrue("V6Engine", car.engine instanceof V6Engine);
        } finally {
            context.close();
        }
    }
}
