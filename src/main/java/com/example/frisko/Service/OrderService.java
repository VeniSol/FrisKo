package com.example.frisko.Service;

import com.example.frisko.Entities.Order;
import com.example.frisko.Entities.Status;
import com.example.frisko.Entities.User;
import com.example.frisko.Repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(int id) {
        return orderRepository.findById(id);
    }

    public void save(Order order) {
        orderRepository.save(order);
    }

    public List<Order> findByUser(User user) {
        return orderRepository.findByUser(user);
    }

    public List<Order> findByStatus(Status status) {
        return orderRepository.findByStatus(status);
    }

    public List<Order> findByDriverAndStatus(String driver, Status status) {
        return orderRepository.findByDriverAndStatus(driver, status);
    }
}
