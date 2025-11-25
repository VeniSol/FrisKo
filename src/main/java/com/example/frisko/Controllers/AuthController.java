package com.example.frisko.Controllers;


import com.example.frisko.Cryptography.HashEncoder;
import com.example.frisko.Entities.Role;
import com.example.frisko.Entities.User;
import com.example.frisko.Forms.LoginForm;
import com.example.frisko.Repositories.UserRepository;
import com.example.frisko.Service.CookieService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {
    private final UserRepository userRepository;
    private final HashEncoder hashEncode = new HashEncoder();


    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @PostMapping("/log")
    public String login(@ModelAttribute("login_form") LoginForm loginForm, HttpServletResponse response) {
        User user = userRepository.findByLogin(loginForm.getLogin());
        if (user != null) {
            if (user.getPassword().equals(hashEncode.SHA256(loginForm.getPassword()))) {
                CookieService.setCookie(loginForm.getLogin(), response);
                if (user.getRole() == Role.DELIVERY) return "redirect:/delivery";
                if (user.getRole() == Role.LOGISTICIAN) return "redirect:/logistics";
                return "redirect:/purchase";
            } else {
                return "redirect:/?error";
            }
        } else {
            return "redirect:/?error";
        }
    }


    @PostMapping("/reg")
    public String reg(@ModelAttribute("user") User user, HttpServletResponse response, Model model) {
        if (userRepository.findByLogin(user.getLogin()) != null) {
            return "redirect:/?errorSign";
        }
        user.setPassword(hashEncode.SHA256(user.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
        CookieService.setCookie(user.getLogin(), response);
        return "redirect:/profile";
    }
}
