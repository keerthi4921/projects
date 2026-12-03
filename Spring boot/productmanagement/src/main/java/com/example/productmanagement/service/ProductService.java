
package com.example.productmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product addProduct(Product product) {
        product.setAvailability(product.getQuantity() > 0);
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product updateProduct(int id, Product product) {
        Product existing = getProductById(id);

        existing.setProductName(product.getProductName());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setSupplierName(product.getSupplierName());

        existing.setAvailability(product.getQuantity() > 0);

        return repository.save(existing);
    }

    public void deleteProduct(int id) {
        Product product = getProductById(id);
        repository.delete(product);
    }

    public List<Product> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Product> getByBrand(String brand) {
        return repository.findByBrand(brand);
    }

    public List<Product> getLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<Product> getAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}
