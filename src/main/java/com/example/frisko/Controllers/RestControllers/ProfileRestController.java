package com.example.frisko.Controllers.RestControllers;

import com.example.frisko.Entities.CartItem;
import com.example.frisko.Entities.Order;
import com.example.frisko.Entities.Status;
import com.example.frisko.Entities.User;
import com.example.frisko.Service.AuthService;
import com.example.frisko.Service.CookieService;
import com.example.frisko.Service.OrderService;
import com.example.frisko.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/profile")
public class ProfileRestController {
    final UserService userService;
    final OrderService orderService;
    final AuthService authService;

    public ProfileRestController(UserService userService, OrderService orderService, AuthService authService) {
        this.userService = userService;
        this.orderService = orderService;
        this.authService = authService;
    }

    @PostMapping("/update")
    public String updateUserInfo(@RequestBody User updateUser, HttpServletRequest request, HttpServletResponse response) {
        User user = authService.getCurrentUser(request);
        String login = CookieService.getLoginFromCookie(request);
        if (!login.equals(updateUser.getLogin())) {
            CookieService.setCookie(updateUser.getLogin(), response);
        }
        updateUser.setId(user.getId());
        updateUser.setPassword(user.getPassword());
        updateUser.setRole(user.getRole());
        updateUser.setOrders(user.getOrders());
        updateUser.setAddresses(user.getAddresses());
        userService.save(updateUser);
        return "redirect:/profile";
    }

    @PostMapping("/address")
    public ResponseEntity<?> addAddress(@RequestBody Map<String, String> body, HttpServletRequest request) {
        try {
            String address = body.get("address");
            if (address == null || address.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "Адрес не может быть пустым"));
            }

            User user = authService.getCurrentUser(request);
            if (user == null) {
                return ResponseEntity.status(401).body(Map.of("message", "Пользователь не найден"));
            }

            if (user.getAddresses().contains(address)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Адрес уже добавлен"));
            }

            user.addAddress(address);
            userService.save(user);

            return ResponseEntity.ok().build();

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Ошибка при добавлении адреса"));
        }
    }

    @DeleteMapping("/address")
    public ResponseEntity<?> deleteAddress(@RequestBody Map<String, String> body, HttpServletRequest request) {
        String addressToDelete = body.get("address");
        if (addressToDelete == null || addressToDelete.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Адрес не указан"));
        }
        addressToDelete = addressToDelete.trim();

        User user = authService.getCurrentUser(request);
        if (user == null) {
            return ResponseEntity.status(401).body(Map.of("message", "Пользователь не найден"));
        }

        boolean removed = user.getAddresses().remove(addressToDelete);
        if (!removed) {
            return ResponseEntity.badRequest().body(Map.of("message", "Адрес не найден"));
        }

        userService.save(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getUserOrders(HttpServletRequest request) {
        User user = authService.getCurrentUser(request);
        if (user == null) {
            return ResponseEntity.status(401).build();
        }
        List<Order> orders = orderService.findByUser(user);
        for (Order order : orders) {
            order.setUser(null);
            for (CartItem cartItem : order.getCartItems()) {
                cartItem.setOrder(null);
            }
        }


        return ResponseEntity.ok(orders);
    }


    @PutMapping("/order/edit/{orderId}")
    public ResponseEntity<?> editOrder(@PathVariable Integer orderId, @RequestBody Map<String, Object> updates, HttpServletRequest request) {
        return handleOrderAction(orderId, request, "EDIT", updates);
    }

    @DeleteMapping("/order/cancel/{orderId}")
    public ResponseEntity<?> cancelOrder(@PathVariable Integer orderId, HttpServletRequest request) {
        return handleOrderAction(orderId, request, "CANCEL");
    }

    private ResponseEntity<?> handleOrderAction(Integer orderId, HttpServletRequest request, String action) {
        return handleOrderAction(orderId, request, action, null);
    }

    private ResponseEntity<?> handleOrderAction(Integer orderId, HttpServletRequest request, String action, Map<String, Object> updates) {
        User user = authService.getCurrentUser(request);
        if (user == null) {
            return ResponseEntity.status(401).body(Map.of("message", "Не авторизован"));
        }

        Order order = user.getOrders().stream()
                .filter(o -> o.getId().equals(orderId))
                .findFirst()
                .orElse(null);

        if (order == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Заказ не найден"));
        }

        if (!order.getStatus().equals(Status.PROCESS)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Можно изменять только заказы в обработке"));
        }

        try {
            switch (action) {
                case "REPEAT" -> {
                    Order newOrder = new Order(user, Status.PROCESS, order.getAddress(), order.getTotalSum());
                    newOrder.setCartItems(order.getCartItems().stream()
                            .map(item -> {
                                CartItem copy = new CartItem();
                                copy.setProduct(item.getProduct());
                                copy.setQuantity(item.getQuantity());
                                copy.setOrder(newOrder);
                                return copy;
                            }).toList());
                    user.getOrders().add(newOrder);
                    userService.save(user);
                    return ResponseEntity.ok(Map.of("message", "Заказ повторён"));
                }
                case "EDIT" -> {
                    if (updates.containsKey("address")) {
                        String newAddress = (String) updates.get("address");
                        if (newAddress != null && !newAddress.trim().isEmpty()) {
                            order.setAddress(newAddress.trim());
                        }
                    }
                    userService.save(user);
                    return ResponseEntity.ok(Map.of("message", "Адрес обновлён"));
                }
                case "CANCEL" -> {
                    order.setStatus(Status.CANCELLED);
                    userService.save(user);
                    return ResponseEntity.ok(Map.of("message", "Заказ отменён"));
                }
                default -> {
                    return ResponseEntity.badRequest().body(Map.of("message", "Неизвестное действие"));
                }
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Ошибка: " + e.getMessage()));
        }
    }
}