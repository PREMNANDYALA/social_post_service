package com.socialPost.serviceImpl;

import com.socialPost.config.JwtService;
import com.socialPost.dto.LoginRequestDto;
import com.socialPost.dto.LoginResponseDto;
import com.socialPost.entity.User;
import com.socialPost.service.AuthenticationService;
import com.socialPost.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;

    private final UserService userService;

    private final JwtService jwtService;

    public LoginResponseDto authenticate(LoginRequestDto loginRequest) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUserName(), loginRequest.getPassword()));

        User user = userService.getUserByEmail(loginRequest.getUserName());

        String token = jwtService.generateToken(user);

        LoginResponseDto loginResponse = new LoginResponseDto();

        loginResponse.setToken(token);

        return loginResponse;
    }

}
