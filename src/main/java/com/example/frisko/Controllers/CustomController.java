package com.example.frisko.Controllers;

import com.example.frisko.Entities.User;
import com.example.frisko.Service.CookieService;
import com.example.frisko.Service.ProductService;
import com.example.frisko.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomController {
    final UserService userService;
    final ProductService productService;

    public CustomController(UserService userService, ProductService productService) {
        this.userService = userService;
        this.productService = productService;
    }

    @GetMapping("/custom")
    public String custom(Model model, HttpServletRequest request) {
        String login = CookieService.getLoginFromCookie(request);
        User user = userService.getUserByLogin(login);
        user.setOrders(null);
        model.addAttribute("user", user);
        return "custom";
    }
}
