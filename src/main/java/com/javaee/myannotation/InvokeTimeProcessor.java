package com.javaee.myannotation;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

public class InvokeTimeProcessor {

    public static Object invoke(Object target, String methodName) throws Exception {
        Method method = target.getClass().getMethod(methodName);
        if (method.isAnnotationPresent(PrintInvokeTime.class)) {
            String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            System.out.println("Method call time: " + now);
        }
        return method.invoke(target);
    }
}

