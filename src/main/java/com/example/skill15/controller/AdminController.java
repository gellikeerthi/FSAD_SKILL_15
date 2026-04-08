package com.example.skill15.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @PostMapping("/add")
    public String addEmployee() {
        return "Employee added (ADMIN only)";
    }

    @DeleteMapping("/delete")
    public String deleteEmployee() {
        return "Employee deleted (ADMIN only)";
    }
}