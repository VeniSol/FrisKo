package com.example.frisko.Controllers;

import com.example.frisko.Entities.*;
import com.example.frisko.Service.OrderService;
import com.example.frisko.Service.ProductService;
import com.example.frisko.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class AdminController {

    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    public AdminController(UserService userService, ProductService productService,
                           OrderService orderService) {
        this.userService = userService;
        this.productService = productService;
        this.orderService = orderService;
    }

    @GetMapping("/admin")
    public String admin(Model model, HttpServletRequest request) {
        List<User> users = userService.findAll();
        for (User user : users) {
            user.setPassword(null);
            if (user.getSurname() == null) user.setSurname("");
            if (user.getPatronymic() == null) user.setPatronymic("");
        }
        List<Order> orders = orderService.findAll();
        for (Order order : orders) {
            order.getUser().setOrders(null);
            for (CartItem cartItem : order.getCartItems()) {
                cartItem.setOrder(null);
            }
        }
        model.addAttribute("users", users);
        model.addAttribute("products", productService.findAll());
        model.addAttribute("orders", orders);
        return "admin";
    }


    @PostMapping("/user/{id}")
    @ResponseBody
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody Map<String, String> data) {
        User user = userService.findById(id);
        if (user == null) return ResponseEntity.notFound().build();
        user.setName(data.get("firstName"));
        user.setSurname(data.get("lastName"));
        user.setPatronymic(data.get("middleName"));
        user.setEmail(data.get("email"));
        user.setNumber(data.get("phone"));
        userService.save(user);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/user/{id}/addAddress")
    @ResponseBody
    public ResponseEntity<?> addAddress(@PathVariable int id, @RequestBody Map<String, String> body) {
        User user = userService.findById(id);
        if (user.getAddresses() == null) user.setAddresses(new ArrayList<>());
        user.getAddresses().add(body.get("address"));
        userService.save(user);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/user/{id}/removeAddress")
    @ResponseBody
    public ResponseEntity<?> removeAddress(@PathVariable int id, @RequestBody Map<String, Integer> body) {
        User user = userService.findById(id);
        if (user.getAddresses() != null && body.get("index") < user.getAddresses().size()) {
            user.getAddresses().remove((int) body.get("index"));
            userService.save(user);
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping("/product")
    @ResponseBody
    public Product createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping("/product/{id}")
    @ResponseBody
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        product.setId(id);
        return productService.save(product);
    }

    @DeleteMapping("/product/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteProduct(@PathVariable int id) {
        productService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/order/{id}/status")
    @ResponseBody
    public ResponseEntity<?> updateOrderStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        Order order = orderService.findById(id);
        if (order != null) {
            order.setStatus(Status.valueOf(body.get("status")));
            orderService.save(order);
        }
        return ResponseEntity.ok().build();
    }
}