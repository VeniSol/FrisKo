package com.example.frisko.Controllers;

import com.example.frisko.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {
    @Autowired
    ProductRepository productRepository;

    @GetMapping("/profile")
    public String profile(Model model) {
        return "profile";
    }
}
