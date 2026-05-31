package com.product.demo.Service;

import com.product.demo.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductSerevice {
    List<Product> findAll();
    Product save(Product product);
    Optional<Product> getproductbyid(int id);
    Optional<Product> updateproduct(int id, Product updatedProduct);
    void deleteproduct(int id);
    Optional<Product> getpooductbyname(String name);

}
