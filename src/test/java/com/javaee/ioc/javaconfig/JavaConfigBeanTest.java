package com.javaee.ioc.javaconfig;

import org.junit.Assert;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaConfigBeanTest {

    @Test
    public void testMyBeanLoadedByJavaConfig() {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JavaConfig.class);
        try {
            MyBean myBean = context.getBean(MyBean.class);
            Assert.assertNotNull("MyBean loaded by Java config", myBean);
        } finally {
            context.close();
        }
    }
}

