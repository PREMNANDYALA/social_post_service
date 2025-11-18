package com.socialPost.serviceImpl;

import com.socialPost.dto.RegisterUserDto;
import com.socialPost.entity.User;
import com.socialPost.exceptions.BadRequestException;
import com.socialPost.exceptions.EntityNotFoundException;
import com.socialPost.repository.UserRepository;
import com.socialPost.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Log4j2
@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public void registerUser(RegisterUserDto registerUser) {

        Optional<User> user = userRepository.findByEmail(registerUser.getEmail());

        if (user.isPresent()) {
            log.error("User already exist with this email : [{}]", registerUser.getMobileNumber());
            throw new BadRequestException("User already exist with this email");
        }

        User registerNewUser = new User();

        registerNewUser.setMobileNumber(registerUser.getMobileNumber());

        registerNewUser.setEmail(registerUser.getEmail());

        registerNewUser.setPassword(passwordEncoder.encode(registerUser.getPassword()));

        userRepository.save(registerNewUser);

    }

    public User getUserByEmail(String email) {

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            log.error("User not found with email : [{}]", email);
            throw new EntityNotFoundException("User Not Found");
        }
        return user.get();
    }

}
