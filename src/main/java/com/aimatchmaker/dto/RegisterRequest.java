package com.aimatchmaker.controller;

import com.aimatchmaker.dto.RegisterRequest;
import com.aimatchmaker.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        userService.register(request.getPhone(), request.getPassword());
        return "注册成功";
    }

    @PostMapping("/login")
    public String login(@RequestBody RegisterRequest request) {
        boolean ok = userService.login(request.getPhone(), request.getPassword());
        return ok ? "登录成功" : "登录失败";
    }
}