package com.web.basic.controller;

import com.web.basic.model.Product;
import com.web.basic.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;
    
    @Autowired
    public ProductController(ProductService product){
        this.service = product;
    }
    public String getProducts(){
        return "";
    }
    
    @GetMapping("/products/")
    public List<Product> listProduct(){
        return service.getProducts();
    }
    
    @GetMapping("/products/{prodId}/")
    public Product getProduct(@PathVariable int prodId){
        System.out.println(prodId);
        return service.getProductById(prodId);
    }
    
    @PostMapping("/products/")
    public void createProduct(@RequestBody Product prod){
        service.addProduct(prod);
    }
    
    @PutMapping("/products/{prodId}/")
    public Product putProduct(@RequestBody Product prod, @PathVariable int prodId){
        service.putProduct(prodId, prod);
        return prod;
    }
    
    @DeleteMapping("/products/{prodId}/")
    public void deleteProduct(@PathVariable int prodId){
        service.deleteProduct(prodId);
    }
}
