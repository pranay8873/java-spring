package com.product.demo.controler;

import com.product.demo.Service.ProductServiceImp;
import com.product.demo.model.Product;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class ProductControler {
    private final ProductServiceImp productServiceImp;
//    ProductControler(ProductServiceImp productServiceImp) {
//        this.productServiceImp = productServiceImp;
//    }
    @GetMapping("/products")
    public List<Product> findAll() {
        return productServiceImp.findAll();
    }
    @PostMapping("/products")
    public Product save(@RequestBody Product product) {
        return productServiceImp.save(product);
    }
    @GetMapping("/products/id/{id}")
    public Optional<Product> getproductbyid(@PathVariable int id) {
        return productServiceImp.getproductbyid(id);
    }
    @PutMapping("/products/{id}")
    public Optional<Product> updateproduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        return productServiceImp.updateproduct(id, updatedProduct);
    }
    @DeleteMapping("/products/id/{id}")
    public void deleteproduct(@PathVariable int id) {
        productServiceImp.deleteproduct(id);
    }
    @GetMapping("/products/name/{name}")
    public Optional<Product> getpooductbyname(@PathVariable String name) {
        return productServiceImp.getpooductbyname(name);
    }


}
