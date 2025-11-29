package com.demoecom.demo.service;
import com.demoecom.demo.model.Product;


import com.demoecom.demo.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class ProductService {

//    @Getter
//    List<Product> products= new ArrayList<>(Arrays.asList(new Product(101, "Laptop", "this is laptop",500),
//            new Product(102,"Tablet","this is tablet",500),
//            new Product(103,"Mobile","this is Mobile",700)
//    ));
        @Autowired
        ProductRepo productRepo;
    public List<Product> getProducts(){
        return productRepo.findAll();

    }
    public Product getproductbyId(int productId){
//     return products.stream().filter(p -> p.getProductId()==productId).findFirst().get();
        return productRepo.findById(productId).get();
    }

    private int productIdCounter = 1;
    public Product CreateProduct(@RequestBody Product product){

//              Product productWithId = new Product(
//                      productIdCounter++,                // generated ID
//                      product.getProductName(),          // name from controller
//                      product.getProductDescription(),   // description
//                      product.getProductPrice()          // price
//              );
//
//        products.add(productWithId);           // store in ArrayList
//        return productWithId;
          return productRepo.save(product);


    }

    public void  updateProduct(Product product) {

//        for(int index = 0; index < products.size(); index++){
//            if (products.get(index).getProductId() == product.getProductId()) {
//                 products.set(index, product);
//
//            }
//
//        }
        productRepo.save(product);

    }

    public void deleteProduct(Product product) {
//        for(int index=0; index<products.size();index++){
//            if(products.get(index).getProductId()== product.getProductId()){
//                 products.remove(index);
//            }
//        }
        productRepo.delete(product);
    }
}
