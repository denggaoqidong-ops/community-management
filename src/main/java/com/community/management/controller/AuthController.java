package com.community.management.controller;

import com.community.management.dto.LoginRequest;
import com.community.management.dto.LoginResponse;
import com.community.management.dto.RegisterRequest;
import com.community.management.entity.Result;
import com.community.management.service.UserService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse response = userService.login(request);
            return Result.success(response);
        } catch (BadCredentialsException e) {
            return Result.error(401, e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterRequest request) {
        try {
            userService.register(request);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.error(400, e.getMessage());
        }
    }

    @GetMapping("/me")
    public Result<?> getCurrentUser(Authentication authentication) {
        if (authentication == null || authentication.getCredentials() == null) {
            return Result.unauthorized("未登录");
        }
        Long userId = (Long) authentication.getCredentials();
        return Result.success(userService.getUserById(userId));
    }
}
