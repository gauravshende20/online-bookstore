package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.auth.AuthResponse;
import com.gaurav.bookstore.dto.auth.LoginRequest;
import com.gaurav.bookstore.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}

