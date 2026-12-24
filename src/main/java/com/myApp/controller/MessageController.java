package com.myApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MessageController {

    @GetMapping("/hello")
    public String helloPage(Model model) {
        model.addAttribute("message", "Hello, Spring MVC!");
        return "helloView";  // templates/helloView.html が描画される
    }
}