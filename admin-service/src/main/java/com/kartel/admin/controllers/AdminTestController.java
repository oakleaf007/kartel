package com.kartel.admin.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminTestController {

    @GetMapping("/api/v1/admin/test")
    public String test() {
        return "Admin authorization successful!";
    }
}