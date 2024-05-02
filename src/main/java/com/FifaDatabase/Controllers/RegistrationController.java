package com.FifaDatabase.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.FifaDatabase.Service.UserRegistrationService;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final UserRegistrationService userService;

    public RegistrationController(UserRegistrationService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String registerUser(@RequestParam String email, @RequestParam String password) {
        userService.registerNewUser(email, password);
        System.out.println("registered");
        return "redirect:/login";
    }
}