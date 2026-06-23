package com.demo3;
/*
 <bean id="p" class="com.demo.Passanger" autowire="byType" >
    </bean>
 */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component(value = "p")
public class Passanger {

    private Vehicle vehicle;

    //ctr
    public Passanger() {
        System.out.println("Passanger object created");
    }

    //parameterized
    public Passanger(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Autowired
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public void travel() {
        vehicle.move();
    }

}
