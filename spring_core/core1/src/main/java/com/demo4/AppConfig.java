package com.demo4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.demo4")
public class AppConfig {
    //configuration of passanger bean
    @Bean(name = "p")
    @Scope("singleton")
    public Passanger passanger(Vehicle vehicle) {
        Passanger passanger = new Passanger();
        passanger.setVehicle(vehicle);
        return  passanger;
    }
    //configuration of vehicle bean
    @Bean
    @Scope("singleton")
    public Vehicle vehicle() {
        return new Car();
    }
}
