package com.mob.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello Spring AI";
    }
    @GetMapping("/status")
    public String status() {
        return "Applicationn is runung and up !!";
    }
}