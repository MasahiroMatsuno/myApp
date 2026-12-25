package com.myApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    @GetMapping("/profile")
    public String profilePage(Model model) {
        model.addAttribute("name", "松野雅大(まつのまさひろ)");
        model.addAttribute("comment", "Javaを勉強中です！よろしくお願いします。");
        return "profile";
    }
}