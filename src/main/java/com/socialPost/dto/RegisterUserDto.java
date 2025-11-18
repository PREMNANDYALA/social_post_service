package com.socialPost.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterUserDto {

    @NotBlank(message = "First name is mandatory")
    private String fullName;

    @Email
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotBlank(message = "Mobile number is mandatory")
    @Pattern(regexp = "\\d{10}", message = "Mobile number must be 10 digits long")
    private String mobileNumber;

    @NotBlank(message = "Password is mandatory")
    private String password;

}
