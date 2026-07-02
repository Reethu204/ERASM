package com.erasm.service;

import com.erasm.dto.request.AuthRequest;
import com.erasm.dto.request.ChangePasswordRequest;
import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.AuthResponse;
import com.erasm.dto.response.EmployeeResponse;

public interface AuthService {

    AuthResponse login(AuthRequest request);

    EmployeeResponse register(EmployeeRequest request);
    void logout();
    void changePassword(ChangePasswordRequest request);

}