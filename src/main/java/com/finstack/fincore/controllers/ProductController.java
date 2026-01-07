package com.finstack.fincore.controllers;

import com.finstack.fincore.entities.Product;
import com.finstack.fincore.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/list")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> allProducts = productService.getAllProducts();
        return ResponseEntity.ok(allProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Product>> getProduct(@PathVariable Long id) {
        Optional<Product> product = productService.getProduct(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping(params = "search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String search) {

        List<Product> products = productService.searchProduct(search);

        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody(required = false) Product product) {
       Product responseProduct = productService.createProduct(product);

       return ResponseEntity.ok(responseProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteProduct(@PathVariable Long id) {
        Boolean response = productService.deleteProduct(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Optional<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Optional<Product> savedProduct = productService.updateProduct(id, product);
        return ResponseEntity.ok(savedProduct);
    }

}
