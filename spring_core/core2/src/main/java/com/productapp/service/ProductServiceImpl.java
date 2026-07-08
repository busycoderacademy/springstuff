package com.productapp.service;

import com.productapp.dto.Product;
import com.productapp.repo.ProductRepo;
import com.productapp.repo.ProductRepoMapImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service(value = "productService")
public class ProductServiceImpl implements  ProductService {

    private ProductRepo repo;

    @Autowired
    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    @Override
    public Product saveProduct(Product product) {
        return repo.saveProduct(product);
    }

    @Override
    public List<Product> getAll() {
        return repo.getAll();
    }

    @Override
    public Product getById(int id) {
        return repo.getById(id);
    }

    @Override
    public void deleteById(int id) {
        repo.deleteById(id);
    }
}
