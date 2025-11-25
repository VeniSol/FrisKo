package com.example.frisko.Controllers;

import com.example.frisko.Entities.User;
import com.example.frisko.Service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class ProfileController {
    private final AuthService authService;

    public ProfileController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/profile")
    public String profile(Model model, HttpServletRequest request) {
        User user = authService.getCurrentUser(request);
        user.setOrders(null);
        model.addAttribute("user", user);
        model.addAttribute("addresses", new ArrayList<>(user.getAddresses()));
        return "profile";
    }


}