package com.erp.erp.controller;

import org.springframework.web.bind.annotation.*;
import com.erp.erp.model.Product;
import java.util.List;
import java.util.ArrayList;

@RestController
public class ProductController {

    List<Product> products = new ArrayList<>();

    // ➕ Add Product
    @PostMapping("/products")
    public String addProduct(@RequestBody Product product) {
        products.add(product);
        return "Product Added";
    }

    // 📄 Get Products
    @GetMapping("/products")
    public List<Product> getProducts() {
        return products;
    }
}
