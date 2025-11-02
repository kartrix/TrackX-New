package com.trackx.authentication_service.service;

import com.trackx.authentication_service.entity.User;
import com.trackx.authentication_service.model.LoginResponse;
import com.trackx.authentication_service.model.RegisterRequest;
import com.trackx.authentication_service.model.RegisterResponse;
import java.util.Map;


public interface UserService {
      RegisterResponse registerUser(RegisterRequest registerRequest);
      boolean isUserExists(String username);
      boolean isPasswordStrong(String password);
      User fetchUserByUsername(String username);
      LoginResponse putLoginResponse(String username);
      Map<String, String> setCookieSetup(String username);
}
