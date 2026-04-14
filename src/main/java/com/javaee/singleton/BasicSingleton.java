package com.javaee.singleton;

public class BasicSingleton {

    private static BasicSingleton instance;

    private BasicSingleton() {
        System.out.println("BasicSingleton 对象已创建");
    }

    public static BasicSingleton getInstance() {
        if (instance == null) {
            instance = new BasicSingleton();
        }
        return instance;
    }
}

