package com.iffomko.springsecurity.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/registration-success")
    public String registrationSuccess() {
        return "redirect:/login?registrationSuccess";
    }
}
