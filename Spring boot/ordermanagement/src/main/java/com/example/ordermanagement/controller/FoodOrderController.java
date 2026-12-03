
package com.example.ordermanagement.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.ordermanagement.entity.FoodOrder;
import com.example.ordermanagement.service.FoodOrderService;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService orderService;

    public FoodOrderController(FoodOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public FoodOrder addOrder(@RequestBody FoodOrder order) {
        return orderService.addOrder(order);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public FoodOrder getOrderById(@PathVariable int id) {
        return orderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder updateOrder(
            @PathVariable int id,
            @RequestBody FoodOrder order) {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable int id) {
        return orderService.deleteOrder(id);
    }

    @GetMapping("/customer/{name}")
    public List<FoodOrder> getOrdersByCustomer(
            @PathVariable String name) {
        return orderService.getOrdersByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<FoodOrder> getOrdersByStatus(
            @PathVariable String status) {
        return orderService.getOrdersByStatus(status);
    }

    @GetMapping("/date/{date}")
    public List<FoodOrder> getOrdersByDate(
            @PathVariable LocalDate date) {
        return orderService.getOrdersByDate(date);
    }
}
