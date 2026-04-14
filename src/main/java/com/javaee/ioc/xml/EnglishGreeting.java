package com.javaee.ioc.xml;


public class EnglishGreeting implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("How's the weather? Still more predictable than my code?");
        System.out.println("See you later, I’m off to refactor my life!");
        System.out.println("Have a good day! May your bugs be minimal and your coffee strong!");
    }
}
