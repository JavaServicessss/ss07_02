package com.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    @GetMapping("/test-aop")
    public String test() {
        userService.getUserById(123L);
        // Call second method
        userService.deleteUser(123L);
        return "Running complete, please check your Console logs!";
    }
}
