package com.socialPost.controller;

import com.socialPost.dto.LoginRequestDto;
import com.socialPost.dto.LoginResponseDto;
import com.socialPost.dto.RegisterUserDto;
import com.socialPost.service.AuthenticationService;
import com.socialPost.service.UserService;
import com.socialPost.utility.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final UserService userService;

    private final AuthenticationService authenticationService;

    @PostMapping(value = "/signUp")
    @Operation(summary = "Sign Up", description = "To register a new user")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody RegisterUserDto registerUser) {

        userService.registerUser(registerUser);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "User registered in successfully"));
    }

    @PostMapping(value = "/login")
    @Operation(summary = "Login", description = "Responsible for user login")
    public ResponseEntity<ApiResponse> authenticate(@RequestBody LoginRequestDto loginRequest) {

        LoginResponseDto loginResponse = authenticationService.authenticate(loginRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "User logged in successfully", loginResponse));
    }

}
