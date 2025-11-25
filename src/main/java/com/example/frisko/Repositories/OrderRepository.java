package com.example.frisko.Repositories;


import com.example.frisko.Entities.Order;
import com.example.frisko.Entities.Status;
import com.example.frisko.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    Order findById(int id);

    List<Order> findByUser(User user);

    List<Order> findByStatus(Status status);

    List<Order> findByDriverAndStatus(String driver, Status status);
}
