package com.socialPost.service;

import com.socialPost.dto.LoginRequestDto;
import com.socialPost.dto.LoginResponseDto;

public interface AuthenticationService {

    LoginResponseDto authenticate(LoginRequestDto loginRequest);

}
