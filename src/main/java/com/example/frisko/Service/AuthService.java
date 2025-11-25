package com.example.frisko.Service;

import com.example.frisko.Entities.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserService userService;

    public AuthService(UserService userService) {
        this.userService = userService;
    }

    public User getCurrentUser(HttpServletRequest request) {
        String login = CookieService.getLoginFromCookie(request);
        if (login == null) return null;
        return userService.getUserByLogin(login);
    }
}
