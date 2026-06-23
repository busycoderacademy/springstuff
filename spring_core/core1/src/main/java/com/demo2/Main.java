package com.demo2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
//        Passanger passanger = new Passanger();
//        Vehicle vehicle = new Car();
//        passanger.setVehicle(vehicle);
      //  passanger.travel();
        //using ApplicationContext to get the beans
        ApplicationContext context = new ClassPathXmlApplicationContext("demo2.xml");

        Passanger passanger = (Passanger) context.getBean("p");
//
//        Passanger passanger2 = (Passanger) context.getBean("p");

        //are they same
//        System.out.println(passanger == passanger2);
//
        passanger.travel();
    }
}
