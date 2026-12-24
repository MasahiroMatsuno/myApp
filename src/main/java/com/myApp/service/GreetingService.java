package com.myApp.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String greet(String name) {
        return "こんにちは、" + name + " さん！";
    }
}