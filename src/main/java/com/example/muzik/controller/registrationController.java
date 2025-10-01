package com.example.muzik.controller;


import com.example.muzik.model.User;
import com.example.muzik.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;

@Controller
public class registrationController {

    private final UserService userService;

    public registrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/registrationPage")
    public String regPage(Model model)
    {
        model.addAttribute("user", new User());
        return "registrationPage";
    }


    @PostMapping("/registrationPage")
    public String regSubmit(@ModelAttribute User user,Model model, RedirectAttributes redirectAttributes)
    {
        user.setRoles(new ArrayList<>());
        user.getRoles().add("Role_Admin");
        userService.create(user);
        redirectAttributes.addFlashAttribute("successMessage", "Thanks for your registration. Please log in!");
        model.addAttribute("user",user);
        return "redirect:/loginPage";

    }


}
