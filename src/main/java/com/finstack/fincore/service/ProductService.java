package com.finstack.fincore.service;

import com.finstack.fincore.entities.Product;
import com.finstack.fincore.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProduct(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> searchProduct(String search) {
        return productRepository.findByNameContainingIgnoreCase(search);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Boolean deleteProduct(Long id) {
        Boolean isProduct = productRepository.existsById(id);
        if(isProduct) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Product> updateProduct(Long id, Product product) {

        return productRepository.findById(id).map(existingProduct -> {

            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());

            return productRepository.save(existingProduct);
        });

    }

}
