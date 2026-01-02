package com.fitness.userservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message  = "email is required")
    @Email(message = "Invalid message Format")
    private String email;

    @NotBlank(message  = "password is required")
    @Size(min = 6,message = "Password must have a atleast 6 characters")
    private String password;

    private String FirstName;
    private String lastName;

}
