package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
//Aspect= advice + pointcut
@Component(value = "magician")
 public class Magician {

     void doEat(){
        System.out.println("Magician is eating");
    }
    public void doMagic(){
//        if(1==1)
//            throw new RuntimeException("Magic failed");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Magician is doing magic");
    }
}
