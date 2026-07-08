package com.productapp.service;

import com.productapp.dto.Product;

import java.util.List;

public interface ProductService {
    Product saveProduct(Product product);
    List<Product> getAll();
    Product getById(int id);
    void deleteById(int id);
}
