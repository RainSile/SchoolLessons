package com.javaee.ioc.xml;

public class ChineseGreeting implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("吃了没？没吃的话我分你一口电子榨菜～");
        System.out.println("喝奶茶不？第二杯半价，我请客你买单！");
        System.out.println("溜了溜了，5G信号快断了～");
    }
}
