package com.example.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.registration.entity.User;
import com.example.registration.service.UserService;

@Controller
public class RegistrationController {

    @Autowired
    private UserService service;

    @GetMapping("/")
    public String showRegistrationForm(Model model) {

        model.addAttribute("user",
                new User());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute User user) {

        service.saveUser(user);

        return "success";
    }
}