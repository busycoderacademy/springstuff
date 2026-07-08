package com.productapp.controller;

import com.productapp.config.AppConfig;
import com.productapp.dto.Product;
import com.productapp.service.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.util.List;

public class DemoController {
    public static void main(String[] args) {

        ApplicationContext applicationContext=
                new AnnotationConfigApplicationContext(AppConfig.class);
        ProductService productService =
                applicationContext.getBean("productService", ProductService.class);

        //save the product
        Product product = new Product(101, "Laptop", BigDecimal.valueOf(10000),"EL");
        productService.saveProduct(product);


//        //get all products
//        List<Product> products = productService.getAll();
//        //print all product using java 8streams
//        products.forEach(product -> System.out.println(product));
//
//
//        System.out.println("code is woring till line 26");
    }
}
