package com.socialPost.service;

import com.socialPost.dto.RegisterUserDto;
import com.socialPost.entity.User;

public interface UserService {

    void registerUser(RegisterUserDto registerUser);

    User getUserByEmail(String email);

}
