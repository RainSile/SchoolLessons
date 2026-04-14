package com.javaee.myannotation;

public class AnnotationTimeDemo {

    @PrintInvokeTime
    public void start() {
        System.out.println("Car is starting...");
    }

    public static void main(String[] args) throws Exception {
        AnnotationTimeDemo demo = new AnnotationTimeDemo();
        InvokeTimeProcessor.invoke(demo, "start");
    }
}

