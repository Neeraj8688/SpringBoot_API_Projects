package com.demo.neeraj.controller;

import com.demo.neeraj.model.products;
import com.demo.neeraj.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HomeController {
    @Autowired
    productService service;

    @GetMapping("/")
    public String home() {
        return "Spring Boot Working";
    }

    @PostMapping("/addProduct")
    public products addProduct(@RequestBody products product) {
        return service.saveProduct(product);
    }

    @GetMapping("/products")
    public List<products> getProducts() {
        return service.getProducts();
    }

    // Update Product
    @PutMapping("/updateProduct")
    public products updateProduct(@RequestBody products product) {
        return service.saveProduct(product);
    }

    // Delete Product
    @DeleteMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product Deleted";
    }
    @GetMapping("/product/{id}")
    public products getProduct(@PathVariable int id) {
        return service.getProductById(id);
    }

}
