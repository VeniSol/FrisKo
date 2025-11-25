package com.example.frisko.Controllers;

import com.example.frisko.Entities.Order;
import com.example.frisko.Entities.Status;
import com.example.frisko.Entities.User;
import com.example.frisko.Service.AuthService;
import com.example.frisko.Service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class DeliveryController {

    private final OrderService orderService;
    private final AuthService authService;

    public DeliveryController(OrderService orderService, AuthService authService) {
        this.orderService = orderService;
        this.authService = authService;
    }

    @GetMapping("/delivery")
    public String delivery(Model model, HttpServletRequest request) {
        User user = authService.getCurrentUser(request);

        List<Order> currentOrders = detachRelations(orderService.findByDriverAndStatus(user.getName(), Status.TRANSIT));
        List<Order> historyOrders = detachRelations(orderService.findByDriverAndStatus(user.getName(), Status.DELIVERED));

        model.addAttribute("currentOrders", currentOrders);
        model.addAttribute("historyOrders", historyOrders);
        model.addAttribute("user", user);

        return "delivery";
    }

    private List<Order> detachRelations(List<Order> orders) {
        orders.forEach(order -> {
            order.setUser(null);
            order.setCartItems(null);
        });
        return orders;
    }

    @PostMapping("/driver/setStatusDelivered")
    @ResponseBody
    public ResponseEntity<?> setStatusDelivered(@RequestBody Integer orderId) {
        try {
            Order order = orderService.findById(orderId);
            if (order == null || !Status.TRANSIT.equals(order.getStatus())) {
                return ResponseEntity.badRequest().body("Заказ не найден или уже доставлен");
            }

            order.setStatus(Status.DELIVERED);
            order.setDeliveryDate(LocalDateTime.now());
            orderService.save(order);

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Ошибка сервера");
        }
    }


}