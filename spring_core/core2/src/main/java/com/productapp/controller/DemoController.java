package com.productapp.controller;

import com.productapp.config.AppConfig;
import com.productapp.dto.Product;
import com.productapp.service.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class DemoController {
    public static void main(String[] args) {
        ApplicationContext applicationContext=
                new AnnotationConfigApplicationContext(AppConfig.class);
        ProductService productService =
                applicationContext.getBean("productService", ProductService.class);

        //get all products
        List<Product> products = productService.getAll();
        //print all product using java 8streams
        products.forEach(product -> System.out.println(product));


    }
}
