package com.javaee.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class ReflectionExample {
    public static void main(String[] args) throws Exception {
        // 使用反射机制获取 Book 类的 Class 对象
        Class<Book> bookClass = Book.class;

        // 使用默认无参构造方法创建 Book 对象
        Constructor<Book> constructor = bookClass.getConstructor();
        Book book = constructor.newInstance();

        // 获取 setTitle 方法，并使用反射设置属性值
        Method method = bookClass.getMethod("setTitle", String.class);
        method.invoke(book,"平凡的世界");
        System.out.println(book.getTitle());

    }
        
}
