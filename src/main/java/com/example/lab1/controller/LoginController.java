package com.example.lab1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class LoginController {
    @RequestMapping("/login/{action}")
    public String lofin(Model model, @PathVariable("action") String action) {
        switch (action) {
            case "form" -> model.addAttribute("message", "Login");
            case "success" -> model.addAttribute("message", "Login Success");
            case "failure" -> model.addAttribute("message", "Login Failure");
            case "exit" -> model.addAttribute("message", "Logout Success");
            default -> model.addAttribute("message", "");
        }
        return "login";
    }
}
