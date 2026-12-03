
package com.example.ordermanagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ordermanagement.entity.FoodOrder;

@Repository
public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Integer> {

    List<FoodOrder> findByCustomerNameContainingIgnoreCase(
        String customerName);

    List<FoodOrder> findByOrderStatusIgnoreCase(
        String orderStatus);

    List<FoodOrder> findByOrderDate(LocalDate orderDate);
}
