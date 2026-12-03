
package com.example.productmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product addProduct(@Valid @RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable int id,
            @Valid @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(
            @PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/brand/{brand}")
    public List<Product> getByBrand(
            @PathVariable String brand) {
        return service.getByBrand(brand);
    }

    @GetMapping("/low-stock/{quantity}")
    public List<Product> getLowStock(
            @PathVariable int quantity) {
        return service.getLowStock(quantity);
    }

    @GetMapping("/available")
    public List<Product> getAvailableProducts() {
        return service.getAvailableProducts();
    }
}
