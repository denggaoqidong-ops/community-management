package com.community.management.service;

import com.community.management.dto.LoginRequest;
import com.community.management.dto.LoginResponse;
import com.community.management.dto.RegisterRequest;
import com.community.management.entity.User;

public interface UserService {

    LoginResponse login(LoginRequest request);

    void register(RegisterRequest request);

    User getUserById(Long id);
}
