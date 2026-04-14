package com.javaee.ioc.xml;

public class CantoneseGreeting implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("Nei hou, hou noi mou gin.");
        System.out.println("Sik zo faan mei a?");
    }
}

