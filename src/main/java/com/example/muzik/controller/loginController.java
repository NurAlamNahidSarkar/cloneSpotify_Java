package com.example.muzik.controller;

import com.example.muzik.dto.LoginDto;
import com.example.muzik.service.UserService;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class loginController {

    private final UserService userService;

    public loginController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/loginPage")
    public String loginPage(@RequestParam(value = "error", required = false) String error, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken)) {
            return "redirect:/userDashboard";
        } else {
            model.addAttribute("login", new LoginDto());

            // Add error message if login failed
            if (error != null) {
                model.addAttribute("errorMessage", "Email or password invalid. Please try again!");
            }

            return "loginPage";
        }
    }
}


