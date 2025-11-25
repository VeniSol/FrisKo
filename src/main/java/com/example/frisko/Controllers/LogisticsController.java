package com.example.frisko.Controllers;

import com.example.frisko.Entities.Order;
import com.example.frisko.Entities.Role;
import com.example.frisko.Entities.Status;
import com.example.frisko.Entities.User;
import com.example.frisko.Service.AuthService;
import com.example.frisko.Service.OrderService;
import com.example.frisko.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class LogisticsController {


    private final UserService userService;
    private final OrderService orderService;
    private final AuthService authService;

    public LogisticsController(UserService userService, OrderService orderService, AuthService authService) {
        this.userService = userService;
        this.orderService = orderService;
        this.authService = authService;
    }

    @GetMapping("/logistics")
    public String logistics(Model model, HttpServletRequest request) {
        User user = authService.getCurrentUser(request);
        user.setOrders(null);

        List<User> drivers = userService.findByRole(Role.DELIVERY);
        drivers.forEach(driver -> driver.setOrders(null));

        List<Order> ordersProcess = detachRelations(orderService.findByStatus(Status.PROCESS));
        List<Order> ordersTransit = detachRelations(orderService.findByStatus(Status.TRANSIT));
        List<Order> ordersDelivered = detachRelations(orderService.findByStatus(Status.DELIVERED));
        List<Order> ordersCancelled = detachRelations(orderService.findByStatus(Status.CANCELLED));

        model.addAttribute("user", user);
        model.addAttribute("drivers", drivers);
        model.addAttribute("ordersProcess", ordersProcess);
        model.addAttribute("ordersTransit", ordersTransit);
        model.addAttribute("ordersDelivered", ordersDelivered);
        model.addAttribute("ordersCancelled", ordersCancelled);
        return "logistics";
    }

    private List<Order> detachRelations(List<Order> orders) {
        orders.forEach(order -> {
            order.setUser(null);
            order.setCartItems(null);
        });
        return orders;
    }

    @PostMapping("/logistic/newDriver")
    @ResponseBody
    public String setDriver(@RequestBody String data) throws ParseException {
        JSONObject jsonData = (JSONObject) new JSONParser().parse(data);
        int orderId = Math.toIntExact((long) jsonData.get("orderId"));
        int driverId = Math.toIntExact((long) jsonData.get("driverId"));
        Order order = orderService.findById(orderId);
        User driver = userService.findById(driverId);
        order.setDriver(driver.getName());
        order.setStatus(Status.TRANSIT);
        orderService.save(order);
        return "{result:'complete'}";
    }


}