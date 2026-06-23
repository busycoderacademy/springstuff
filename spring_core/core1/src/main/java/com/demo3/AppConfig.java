package com.demo3;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/*
    <context:annotation-config/>
    <!--look inside the package and find the components -->
    <context:component-scan base-package="com.demo2"/>
 */
@Configuration
@ComponentScan(basePackages = "com.demo3")
public class AppConfig {
}
