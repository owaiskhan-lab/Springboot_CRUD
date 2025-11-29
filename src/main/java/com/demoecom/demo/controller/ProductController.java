package com.demoecom.demo.controller;


import com.demoecom.demo.model.Product;
import com.demoecom.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getProducts();
    }

    @GetMapping("/products/{productId}")
    public Product getproductbyId(@PathVariable int productId) {
        return service.getproductbyId(productId);


    }

    @PostMapping("/products")
    public ResponseEntity<Product> CreateProduct(@RequestBody Product product){
        Product savedProduct = service.CreateProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product){

        service.updateProduct(product);

    }
    @DeleteMapping("/products")
    public void deleteProduct(@RequestBody Product product){
        service.deleteProduct(product);
    }

} 