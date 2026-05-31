package com.product.demo.Service;

import com.product.demo.Repository.ProductRepository;
import com.product.demo.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductSerevice {
    private final ProductRepository productRepository;

//    public ProductServiceImp(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> getproductbyid(int id) {
        return productRepository.getproductbyid(id);
    }

    @Override
    public Optional<Product> updateproduct(int id, Product updatedProduct) {
        return productRepository.updateproduct(id, updatedProduct);
    }

    @Override
    public void deleteproduct(int id) {
        productRepository.deleteproduct(id);
    }
    @Override
    public Optional<Product> getpooductbyname(String name) {
        return productRepository.getpooductbyname(name);
    }
}
