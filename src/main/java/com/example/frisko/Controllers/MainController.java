package com.example.frisko.Controllers;

import com.example.frisko.Entities.User;
import com.example.frisko.Forms.LoginForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("login_form", new LoginForm());
        return "main";
    }
}
