package com.demo;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Aspect //aspect=advice + pointcut
public class AudienceAspect {
    @AfterReturning("execution(public void doMagic())")
    public void clapping(JoinPoint jp){
        System.out.println(jp.getSignature().getName());
        System.out.println("Audience is clapping");
    }

    @AfterThrowing(pointcut = "execution(public void doMagic())", throwing = "ex")
    public void handleEx(Exception ex){
        System.out.println(ex.getMessage());
    }

    @Around("execution( * *.*.*(..))")
    public void timing(ProceedingJoinPoint pjp) throws  Throwable {

        long start = System.currentTimeMillis();
        pjp.proceed();
        long end = System.currentTimeMillis();
        //getting knowede of what is happening
        System.out.println(pjp.getSignature().getName());
        System.out.println("Time taken: " + (end - start));

    }


//    @Pointcut("execution(public void doMagic())")
//    public void demo(){}
//
//    @AfterReturning("demo()")
//    public void clapping(){
//        System.out.println("Audience is clapping");
//    }
}
