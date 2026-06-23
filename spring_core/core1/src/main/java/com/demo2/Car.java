package com.demo2;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//  <bean id="v2" class="com.demo.Car" primary="true"/>
@Component(value = "v2")
public class Car implements Vehicle {
    @Override
    public void move() {
        System.out.println("car is moving");
    }
}