
package com.example.ordermanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ordermanagement.entity.FoodOrder;
import com.example.ordermanagement.repository.FoodOrderRepository;

@Service
public class FoodOrderService {

    private final FoodOrderRepository orderRepository;

    public FoodOrderService(FoodOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private void validateOrder(FoodOrder order) {

        if (order.getCustomerName() == null ||
            order.getCustomerName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Customer name is required");
        }

        if (order.getPhoneNumber() == null ||
            order.getPhoneNumber().isBlank() ||
            order.getPhoneNumber().length() > 15) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Valid phone number is required");
        }

        if (order.getFoodName() == null ||
            order.getFoodName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Food name is required");
        }

        if (order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        if (order.getPrice() <= 0 ||
            !Double.isFinite(order.getPrice())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price must be greater than zero");
        }

        if (order.getOrderStatus() == null ||
            !List.of("PENDING", "PREPARING", "DELIVERED", "CANCELLED")
                .contains(order.getOrderStatus().toUpperCase())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid order status");
        }

        if (order.getOrderDate() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Order date is required");
        }
    }

    public FoodOrder addOrder(FoodOrder order) {

        validateOrder(order);

        order.setOrderStatus(order.getOrderStatus().toUpperCase());
        order.setTotalAmount(order.getQuantity() * order.getPrice());

        return orderRepository.save(order);
    }

    public List<FoodOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public FoodOrder getOrderById(int id) {

        return orderRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Order not found"));
    }

    public FoodOrder updateOrder(int id, FoodOrder updatedOrder) {

        FoodOrder order = getOrderById(id);

        validateOrder(updatedOrder);

        order.setCustomerName(updatedOrder.getCustomerName());
        order.setPhoneNumber(updatedOrder.getPhoneNumber());
        order.setFoodName(updatedOrder.getFoodName());
        order.setQuantity(updatedOrder.getQuantity());
        order.setPrice(updatedOrder.getPrice());
        order.setOrderStatus(updatedOrder.getOrderStatus().toUpperCase());
        order.setOrderDate(updatedOrder.getOrderDate());

        order.setTotalAmount(
            updatedOrder.getQuantity() * updatedOrder.getPrice());

        return orderRepository.save(order);
    }

    public String deleteOrder(int id) {

        FoodOrder order = getOrderById(id);

        orderRepository.delete(order);

        return "Order deleted successfully";
    }

    public List<FoodOrder> getOrdersByCustomer(String name) {
        return orderRepository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<FoodOrder> getOrdersByStatus(String status) {
        return orderRepository.findByOrderStatusIgnoreCase(status);
    }

    public List<FoodOrder> getOrdersByDate(LocalDate date) {
        return orderRepository.findByOrderDate(date);
    }
}
