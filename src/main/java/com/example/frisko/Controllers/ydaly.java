//package com.example.frisko.Controllers;
//
//import jakarta.servlet.http.Cookie;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import com.example.frisko.Entities.*;
//import com.example.frisko.Repositories.CartItemRepository;
//import com.example.frisko.Repositories.OrderRepository;
//import com.example.frisko.Repositories.ProductRepository;
//import com.example.frisko.Repositories.UserRepository;
//import org.apache.tomcat.util.json.JSONParser;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.text.ParseException;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Controller
//public class MainController {
//
//    @Autowired
//    UserRepository userRepository;
//    @Autowired
//    ProductRepository productRepository;
//    @Autowired
//    private OrderRepository orderRepository;
//    @Autowired
//    private CartItemRepository cartItemRepository;
//
//    @GetMapping("/")
//    public String home(Model model) {
//
//        model.addAttribute("user", new User());
//        return "main";
//    }
//
//    @GetMapping("/order")
//    public String order(Model model, HttpServletRequest request) {
//        model.addAttribute("products", productRepository.findAll());
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//        user.setOrders(null);
//        model.addAttribute("user", user);
//        return "order";
//    }
//
//    @PostMapping("/order")
//    @ResponseBody
//    public String SentOrder(@RequestBody String requestDataList, HttpServletRequest request) throws ParseException {
//        System.out.println(requestDataList);
//        JSONObject jsonData = (JSONObject) new JSONParser().parse(requestDataList);
//        String nameUser = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(nameUser);
//        String address = (String) jsonData.get("address");
//        Number totalSum = (Number) jsonData.get("total_sum");
//        Order order = new Order(user, Status.PROCESS, address, Double.parseDouble(totalSum.toString()));
//        order.setOrderDateTime(LocalDateTime.now());
//        orderRepository.save(order);
//        List<Order> orders = orderRepository.findAll();
//        int orderId = orders.getLast().getId();
//        JsonArray cartArray = (JSONArray) jsonData.get("cart");
//        for (int i = 0; i < cartArray.size(); i++) {
//            JSONObject cartItemObject = (JSONObject) cartArray.get(i);
//            int quantity = ((Long) cartItemObject.get("quantity")).intValue();
//            Number totalPrice = (Number) cartItemObject.get("totalPrice");
//            String name = (String) cartItemObject.get("name");
//            Product product = productRepository.findByNameProd(name);
//            CartItem cartItem = new CartItem(quantity, Double.parseDouble(totalPrice.toString()), orderRepository.findById(orderId), product);
//            cartItemRepository.save(cartItem);
//        }
//        return "redirect:/account";
//    }
//
//    @GetMapping("/account")
//    public String account(Model model, HttpServletRequest request) {
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//        model.addAttribute("user", user);
//        List<Order> orders = orderRepository.findByUser(user);
//        for (Order o : orders) {
//            o.setUser(null);
//            for (CartItem cartItem : o.getCartItems()) {
//                cartItem.setOrder(null);
//            }
//        }
//        model.addAttribute("orders", orders);
//        return "account";
//    }
//
//    @PostMapping("/login")
//    public String loginSent(HttpServletResponse response, @ModelAttribute("user") User User) {
//        User user = userRepository.findByLogin(User.getLogin());
//        if (user != null) {
//            if (user.getPassword().equals(User.getPassword())) {
//                setCookie(response, user);
//                if (user.getRole() == Role.DRIVER) return "redirect:/driver";
//                if (user.getRole() == Role.LOGISTICIAN) return "redirect:/logistic";
//                return "redirect:/order";
//            } else {
//                return "redirect:/?error";
//            }
//        } else {
//            return "redirect:/?error";
//        }
//    }
//
//    @PostMapping("/signup")
//    public String signUpSent(HttpServletResponse response, @ModelAttribute("user") User user) {
//        if (userRepository.findByLogin(user.getLogin()) != null) {
//            return "redirect:/?error=reg";
//        }
//        user.setPassword(user.getPassword());
//        user.setRole(Role.USER);
//        userRepository.save(user);
//        setCookie(response, user);
//        return "redirect:/order";
//
//    }
//
//    @PostMapping("/saveUserInfo")
//    public String saveUserInfo(@ModelAttribute("user") User updateUser, HttpServletRequest request, HttpServletResponse response) {
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//
//        if (!login.equals(updateUser.getLogin())) {
//            setCookie(response, updateUser);
//        }
//        updateUser.setId(user.getId());
//        updateUser.setPassword(user.getPassword());
//        updateUser.setRole(user.getRole());
//        updateUser.setOrders(user.getOrders());
//        updateUser.setAddresses(user.getAddresses());
//        userRepository.save(updateUser);
//        return "redirect:/account";
//    }
//
//    @PostMapping("/addAddress")
//    public String addAddress(@RequestParam("address") String address, HttpServletRequest request) {
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//        user.addAddress(address);
//        userRepository.save(user);
//        return "redirect:/account";
//    }
//
//    @PostMapping("/delAddress")
//    public String delAddress(@RequestParam("companyAddress") String address, HttpServletRequest request) {
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//        user.delAddress(address);
//        userRepository.save(user);
//        return "redirect:/account";
//    }
//
//    private void setCookie(HttpServletResponse response, User user) {
//        Cookie cookie = new Cookie("Haruka", user.getLogin());
//        cookie.setMaxAge(24 * 60 * 60);
//        response.addCookie(cookie);
//    }
//
//    public String getCookie(String cookieName, HttpServletRequest request) {
//        Cookie[] cookies = request.getCookies();
//        if (cookies != null) {
//            for (Cookie cookie : cookies) {
//                if (cookie.getName().equals(cookieName)) {
//                    return cookie.getValue();
//                }
//            }
//        }
//        return null;
//    }
//
//    @GetMapping("/driver")
//    public String driver(Model model, HttpServletRequest request) {
//        String login = getCookie("Haruka", request);
//        User user = userRepository.findByLogin(login);
//        List<Order> orders = orderRepository.findByDriverAndStatus(user.getName(), Status.TRANSIT);
//        user.setOrders(null);
//        model.addAttribute("user", user);
//        for (Order order : orders) {
//            order.setUser(null);
//            for (CartItem cartItem : order.getCartItems()) {
//                cartItem.setOrder(null);
//            }
//        }
//        model.addAttribute("orders", orders);
//        return "driver";
//    }
//
//    @GetMapping("/logistic")
//    public String logistic(Model model, HttpServletRequest request) {
//        String login = getCookie("Haruka", request);
//        User logist = userRepository.findByLogin(login);
//        logist.setOrders(null);
//        model.addAttribute("user", logist);
//        List<User> users = userRepository.findByRole(Role.DRIVER);
//        for (User user : users) {
//            user.setOrders(null);
//        }
//        List<Order> ordersProcess = orderRepository.findByStatus(Status.PROCESS);
//        List<Order> ordersTransit = orderRepository.findByStatus(Status.TRANSIT);
//
//        for (Order order : ordersProcess) {
//            order.setUser(null);
//            order.setCartItems(null);
//        }
//        for (Order order : ordersTransit) {
//            order.setUser(null);
//            order.setCartItems(null);
//        }
//
//        model.addAttribute("drivers", users);
//        model.addAttribute("ordersProcess", ordersProcess);
//        model.addAttribute("ordersTransit", ordersTransit);
//        return "logistic";
//    }
//
//    @PostMapping("/logistic/newDriver")
//    @ResponseBody
//    public String setDriver(@RequestBody String data) throws ParseException {
//        JSONObject jsonData = (JSONObject) new JSONParser().parse(data);
//        int orderId = Math.toIntExact((long) jsonData.get("orderId"));
//        int driverId = Math.toIntExact((long) jsonData.get("driverId"));
//        Order order = orderRepository.findById(orderId);
//        User driver = userRepository.findById(driverId);
//        order.setDriver(driver.getName());
//        order.setStatus(Status.TRANSIT);
//        orderRepository.save(order);
//        return "{result:'complete'}";
//    }
//
//    @PostMapping("/driver/setStatusDelivered/{id}")
//    public String setStatusDelivered(@PathVariable int id) {
//        Order order = orderRepository.findById(id);
//        order.setDeliveryDate(LocalDateTime.now());
//        order.setStatus(Status.DELIVERED);
//        orderRepository.save(order);
//        return "redirect:/driver";
//    }
//
//    @GetMapping("/admin")
//    public String admin(Model model) {
//        List<User> users = userRepository.findAll();
//        for (User user : users) {
//            user.setOrders(null);
//        }
//        List<Order> orders = orderRepository.findAll();
//
//        for (Order order : orders) {
//            order.setUser(null);
//            for (CartItem cartItem : order.getCartItems()) {
//                cartItem.setOrder(null);
//            }
//        }
//        model.addAttribute("users", users);
//        model.addAttribute("orders", orders);
//        model.addAttribute("user", new User());
//        return "admin";
//    }
//
//    @PostMapping("/admin/saveUserInfo")
//    public String SaveUserInfoForAdmin(@ModelAttribute("user") User user) {
//        User oldUser = userRepository.findByLogin(user.getLogin());
//        user.setId(oldUser.getId());
//        user.setRole(oldUser.getRole());
//        user.setPassword(oldUser.getPassword());
//        user.setAddresses(oldUser.getAddresses());
//        user.setOrders(oldUser.getOrders());
//        userRepository.save(user);
//        return "redirect:/admin";
//    }
//
//    @PostMapping("admin/deleteOrder/{id}")
//    public String deleteOrder(@PathVariable int id) {
//        orderRepository.deleteById(id);
//        return "redirect:/admin";
//    }
//}
