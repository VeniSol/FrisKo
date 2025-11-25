package com.example.frisko.Controllers;

import com.example.frisko.Entities.*;
import com.example.frisko.Service.*;
import jakarta.servlet.http.HttpServletRequest;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class PurchaseController {
    final UserService userService;
    final OrderService orderService;
    final ProductService productService;
    final CartItemService cartItemService;

    public PurchaseController(UserService userService, OrderService orderService, ProductService productService, CartItemService cartItemService) {
        this.userService = userService;
        this.orderService = orderService;
        this.productService = productService;
        this.cartItemService = cartItemService;
    }

    @GetMapping("/purchase")
    public String purchase(Model model, HttpServletRequest request) {
        String login = CookieService.getLoginFromCookie(request);
        User user = userService.getUserByLogin(login);
        user.setOrders(null);
        model.addAttribute("products", productService.findAllByOrderByIdAsc());
        model.addAttribute("user", user);
        return "purchase";
    }

    @PostMapping("/purchase")
    @ResponseBody
    public String SentOrder(@RequestBody String requestDataList, HttpServletRequest request) throws ParseException {
        System.out.println(requestDataList);
        JSONObject jsonData = (JSONObject) new JSONParser().parse(requestDataList);
        String login = CookieService.getLoginFromCookie(request);
        User user = userService.getUserByLogin(login);
        String address = (String) jsonData.get("address");
        Number totalSum = (Number) jsonData.get("total_sum");
        Order order = new Order(user, Status.PROCESS, address, Double.parseDouble(totalSum.toString()));
        order.setOrderDateTime(LocalDateTime.now());
        orderService.save(order);
        List<Order> orders = orderService.findAll();
        int orderId = orders.getLast().getId();
        JSONArray cartArray = (JSONArray) jsonData.get("cart");
        for (Object o : cartArray) {
            JSONObject cartItemObject = (JSONObject) o;
            int quantity = ((Long) cartItemObject.get("quantity")).intValue();
            double price = ((Number) cartItemObject.get("price")).doubleValue();
            double totalPrice = quantity * price;
            String name = (String) cartItemObject.get("name");
            Product product = productService.findByNameProd(name);
            CartItem cartItem = new CartItem(quantity, totalPrice, orderService.findById(orderId), product);
            cartItemService.save(cartItem);
        }
        return "redirect:/account";
    }
}
