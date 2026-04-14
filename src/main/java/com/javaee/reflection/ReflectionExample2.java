package com.javaee.reflection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ReflectionExample2 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        Book book1 = context.getBean("book1", Book.class);
        Book book2 = context.getBean("book2", Book.class);
        System.out.println("book1: " + format(book1));
        System.out.println("book2: " + format(book2));

        Book first = context.getBean("book1", Book.class);
        Book second = context.getBean("book1", Book.class);
        System.out.println("book1 first == book1 second: " + (first == second));
    }

    private static String format(Book book) {
        return "title=" + book.getTitle()
                + ", author=" + book.getAuthor()
                + ", price=" + book.getPrice()
                + ", press=" + book.getPress();
    }
}

