package com.example.apilimiter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controllerTest {
    @GetMapping("/hello")
    public String Display(){
        return "Hloo From Samreeeeeen";
    }
}
