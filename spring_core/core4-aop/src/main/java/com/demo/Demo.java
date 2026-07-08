package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Demo {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Magician magician = context.getBean("magician", Magician.class);
        System.out.println(magician.getClass());
        magician.doMagic();
        magician.doEat();

    }
}
