package com.product.demo.Repository;

import com.product.demo.Exception.ProductExistsException;
import com.product.demo.Exception.ProductNotFoundException;
import com.product.demo.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository

public class ProductRepository {
    private List<Product> products = new ArrayList<>();

    public List<Product> findAll() {
        return products;
    }

    public Product save(Product product) {
        if (products.stream().anyMatch(p -> p.getId() == product.getId())) {
            throw new ProductExistsException("Product already exists with id: " + product.getId());
        }

        products.add(product);
        return product;
    }
    public Optional<Product> getproductbyid(int id){
        return Optional.of(products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id)));
    }
    public Optional<Product> getpooductbyname(String name){
        if(products.stream().anyMatch(p->p.getName().equalsIgnoreCase(name))) {
            return products.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst();
        }else{
                throw new ProductNotFoundException("Product not found with name: " + name);
            }

    }
    public Optional<Product> updateproduct(int id, Product updatedProduct){
        Optional<Product> existingProduct;
        if (products.stream().anyMatch(p->p.getId()==id)) {
            existingProduct = getproductbyid(id);
                existingProduct.get().setName(updatedProduct.getName());
                existingProduct.get().setPrice(updatedProduct.getPrice());
                existingProduct.get().setManufacturer(updatedProduct.getManufacturer());
                existingProduct.get().setDescription(updatedProduct.getDescription());
                existingProduct.get().setCategory(updatedProduct.getCategory());

        } else {
            throw new ProductNotFoundException("Product not found with id: " + id);
        }
        return existingProduct;
    }
    public void deleteproduct(int id){
        products.removeIf(p->p.getId()==id);
    }



}
