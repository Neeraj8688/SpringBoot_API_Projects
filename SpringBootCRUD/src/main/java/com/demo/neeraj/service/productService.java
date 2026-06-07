package com.demo.neeraj.service;

import com.demo.neeraj.model.products;
import com.demo.neeraj.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productService {
    @Autowired
    productRepository repo;
    public products saveProduct(products product) {
        return repo.save(product);

    }

    public List<products> getProducts() {
        return repo.findAll();
    }
    // Delete
    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
    public products getProductById(int id) {

        return repo.findById(id)
                .orElse(new products(id, null, null));
    }
}
