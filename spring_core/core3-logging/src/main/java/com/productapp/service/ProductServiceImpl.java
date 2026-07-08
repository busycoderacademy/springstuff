package com.productapp.service;

import com.productapp.dto.Product;
import com.productapp.repo.ProductRepo;
import com.productapp.repo.ProductRepoMapImpl;
import lombok.extern.log4j.Log4j2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service(value = "productService")

public class ProductServiceImpl implements  ProductService {

    private ProductRepo repo;

    private Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    @Override
    public Product saveProduct(Product product) {

        long startTime=System.currentTimeMillis();

        Product productSaved= repo.saveProduct(product);
        long endTime=System.currentTimeMillis();

        logger.info("Time taken to save product: " + (endTime - startTime) + "ms");

        return productSaved;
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
