package com.eazybytes.springsecsection1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/Welcome")
    public String sayWelcome(){
        System.out.println("Hai Hello");
        System.out.println("Hai Hello");
        return "Bismillah";
    }
}
