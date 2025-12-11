package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home controller to redirect to employee management page.
 */
@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "redirect:/employees";
    }
}

