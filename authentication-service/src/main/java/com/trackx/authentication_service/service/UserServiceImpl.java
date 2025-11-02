package com.trackx.authentication_service.service;

import com.trackx.authentication_service.entity.Role;
import com.trackx.authentication_service.entity.User;
import com.trackx.authentication_service.model.*;
import com.trackx.authentication_service.repository.RoleRepository;
import com.trackx.authentication_service.repository.UserRepository;
import com.trackx.authentication_service.util.CommonUtil;
import com.trackx.authentication_service.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    JwtUtil jwtUtil;

    @Bean
    BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public RegisterResponse registerUser(RegisterRequest registerRequest) {
        RegisterResponse registerResponse = new RegisterResponse();
        RC rc = new RC();
        if (!isRoleExists(registerRequest)) {
            registerResponse.setMessage("Role Not Found");
            rc.setMessage("failed");
            rc.setCode("2");
            registerResponse.setRc(rc);
            return registerResponse;
        }
        registerRequest.setPassword(passwordEncoder().encode(registerRequest.getPassword()));
        User user = modelMapper.map(registerRequest, User.class);

        userRepository.save(user);
        registerResponse.setMessage("You have successfully registered");
        rc.setMessage("SUCCESS");
        rc.setCode("0");
        registerResponse.setRc(rc);
        return registerResponse;
    }

    public boolean isRoleExists(RegisterRequest registerRequest) {
        for (Role role : registerRequest.getRoles()) {
            return roleRepository.findByName(role.getName()) != null;
        }
        return false;
    }

    @Override
    public boolean isUserExists(String username) {
        User userDetails = userRepository.findByUsername(username);
        return CommonUtil.isNeitherNullOrEmptyObj(userDetails);
    }

    @Override
    public boolean isPasswordStrong(String password) {
        if (password.length() < 8) return false;
        if (!password.matches(".*[A-Z].*")) return false;
        if (!password.matches(".*[a-z].*")) return false;
        return password.matches(".*\\d.*");
    }

    @Override
    public User fetchUserByUsername(String username) {
        return userRepository.fetchUserbyUsername(username);
    }

    @Override
    public LoginResponse putLoginResponse(String username) {

        LoginResponse response = new LoginResponse();
        RC rc = new RC();
        rc.setCode("0");
        rc.setMessage("SUCCESS");
        response.setRc(rc);

        return response;
    }
    public Map<String, String> setCookieSetup(String username) {
        Map<String, String> cookieMap = new HashMap<>();
        cookieMap.put("sessionId", UUID.randomUUID().toString());
        cookieMap.put("token", jwtUtil.generateAccessToken(username));
        cookieMap.put("refresh", jwtUtil.generateFirstRefresh(username));
        try {
            String sessionId = cookieMap.get("sessionId");
            jwtUtil.storeSession(sessionId, cookieMap.get("token"));
        } catch (Exception ex) {
            // ignore
        }
        return cookieMap;
    }


}
