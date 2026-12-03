
package com.example.productmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productmanagement.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByCategory(String category);

    List<Product> findByBrand(String brand);

    List<Product> findByQuantityLessThan(int quantity);

    List<Product> findByAvailabilityTrue();
}
