package com.render.renderpractice.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Value("${spring.application.name}")
    private String name;

    @Value("${application.argument.one}")
    private String one;

    @Value("${application.argument.two}")
    private String two;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("name", name);
        model.addAttribute("one", one);
        model.addAttribute("two", two);

        model.addAttribute("message", "Render Practice deploy working.");
        return "index";

    }

    @GetMapping("/health")
    public String health(Model model) {
        model.addAttribute("message", "OK");
        return "index";
    }
}