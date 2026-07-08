package com.productapp.repo;

import com.productapp.dto.Product;

import java.util.List;

public interface ProductRepo {
    Product saveProduct(Product product);
    List<Product> getAll();
    Product getById(int id);
    void deleteById(int id);
}
