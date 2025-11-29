package com.demoecom.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;



@Component
@Entity
public class Product {
     @Id
    private int productId;
    private String productName;
    private String productDescription;
    private float productPrice;

//    public Product(int productId, String productName, String productDescription, float productPrice) {
//        this.productId = productId;
//        this.productName = productName;
//        this.productDescription = productDescription;
//        this.productPrice = productPrice;
//    }

    public String getProductName() {
        return productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public int getProductId() {
        return productId;
    }









}