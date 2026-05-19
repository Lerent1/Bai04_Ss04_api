package org.example.bai04_ss04.controller;

import org.example.bai04_ss04.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductCOntroller {
    private final List<Product> products = new ArrayList<>();

    public ProductCOntroller() {

        products.add(new Product("P001", "Laptop", 1200.0, 10));
        products.add(new Product("P002", "Mouse", 25.0, 50));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        for (Product product : products) {

            if (product.getProductId().equals(productId)) {

                product.setProductName(updatedProduct.getProductName());
                product.setPrice(updatedProduct.getPrice());
                product.setQuantity(updatedProduct.getQuantity());

                return ResponseEntity.ok(product);
            }
        }

        return ResponseEntity
                .badRequest()
                .body("Product ID not found");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable String productId) {

        for (Product product : products) {

            if (product.getProductId().equals(productId)) {

                products.remove(product);

                return ResponseEntity.ok(
                        "Deleted product with ID: " + productId
                );
            }
        }

        return ResponseEntity
                .badRequest()
                .body("Product ID not found");
    }
}