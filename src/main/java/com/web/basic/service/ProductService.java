package com.web.basic.service;

import com.web.basic.model.Product;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Service
public class ProductService {
    
    List<Product> products = new ArrayList<>(
            Arrays.asList(
                    new Product(1, "nombre", 22),
                    new Product(2, "nombre", 22)
            )
    );
    
    public Product getProductById(int prodId){
        return (products.stream()
                .filter(p ->  p.getId()==prodId)
                .findFirst()
                .orElse(null)
        );
    }
    public void printProducts(List<Product> products){
        for(Product prodi:products){
            System.out.println(prodi.getId());
        }
    }
    public void addProduct(Product prod){
        products.add(prod);
    }
    
    public void putProduct(int prodId, Product product){
        printProducts(products);
        products.replaceAll(product1 -> product1.getId()==prodId ? product : product1);
        printProducts(products);
    }
    
    public void deleteProduct(int prodId){
        products.removeIf(product -> product.getId()==prodId);
    }
}
