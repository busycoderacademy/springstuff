package com.productapp.repo;

import com.productapp.dto.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Repository
@Profile("test")
public class ProductRepoJdbcImpl implements ProductRepo {

    private final Map<Integer, Product> map = new ConcurrentHashMap<>();

    public ProductRepoJdbcImpl() {

        // Dummy Products
        map.put(1, new Product(
                1,
                "Laptop",
                new BigDecimal("75000"),
                "Electronics"));

        map.put(2, new Product(
                2,
                "Mouse",
                new BigDecimal("1200"),
                "Electronics"));

        map.put(3, new Product(
                3,
                "Book",
                new BigDecimal("499"),
                "Education"));
    }

    @Override
    public Product saveProduct(Product product) {
        map.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> getAll() {
        System.out.println("getAll() jdbc version is called");
        return new ArrayList<>(map.values());
    }

    @Override
    public Product getById(int id) {
        return map.get(id);
    }

    @Override
    public void deleteById(int id) {
        map.remove(id);
    }
}