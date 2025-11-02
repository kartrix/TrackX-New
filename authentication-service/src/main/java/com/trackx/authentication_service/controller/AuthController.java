package com.trackx.authentication_service.controller;

import com.trackx.authentication_service.entity.User;
import com.trackx.authentication_service.model.LoginRequest;
import com.trackx.authentication_service.model.LoginResponse;
import com.trackx.authentication_service.model.RegisterRequest;
import com.trackx.authentication_service.model.RegisterResponse;
import com.trackx.authentication_service.service.UserService;
import com.trackx.authentication_service.util.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

     @Autowired
    UserService userService;

    @Autowired
    AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest) {
        RegisterResponse registerResponse = null;
        if (CommonUtil.isNeitherNullOrEmptyObj(registerRequest)) {

            if (userService.isUserExists(registerRequest.getUsername())) {
                return ResponseEntity.badRequest().body(new RegisterResponse());
            }
            if ((userService.isPasswordStrong(registerRequest.getPassword()))) {
                return ResponseEntity.badRequest().body(new RegisterResponse());
            }
            registerResponse = userService.registerUser(registerRequest);
        }
        return ResponseEntity.ok(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user = userService.fetchUserByUsername(loginRequest.getUsername());
        LoginResponse response = userService.putLoginResponse(user.getUsername());
        Map<String, String> cookieMap = userService.setCookieSetup(user.getUsername());
        HttpHeaders headers = new HttpHeaders();

        for (Map.Entry<String, String> entry : cookieMap.entrySet()) {
            ResponseCookie responseCookie = ResponseCookie.from(entry.getKey(), entry.getValue())
                    .path("/")
                    .httpOnly(true)
                    //.secure(true)
                    .sameSite("Strict")
                    .build();
            headers.add(HttpHeaders.SET_COOKIE, responseCookie.toString());

        }
        return ResponseEntity.ok().headers(headers).body(response);

    }
}


