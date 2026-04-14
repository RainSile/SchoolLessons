package com.javaee.singleton;

public class SingletonTest {
    public static void main(String[] args) {
        BasicSingleton s1 = BasicSingleton.getInstance();
        BasicSingleton s2 = BasicSingleton.getInstance();
        BasicSingleton s3 = BasicSingleton.getInstance();

        System.out.println("s1 == s2 : " + (s1 == s2));
        System.out.println("s2 == s3 : " + (s2 == s3));
    }
}
