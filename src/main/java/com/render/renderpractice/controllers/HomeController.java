package com.render.renderpractice.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("message", "Render Practice deploy working.");
        return "index";

    }

    @GetMapping("/health")
    public String health(Model model) {
        model.addAttribute("message", "OK");
        return "index";
    }
}