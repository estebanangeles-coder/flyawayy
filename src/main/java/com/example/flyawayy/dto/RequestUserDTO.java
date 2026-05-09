package com.example.flyawayy.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestUserDTO {

    @NotBlank(message = "First name is required")
    @Pattern(regexp = ".*[A-Z].*", message = "First name must have at least 1 uppercase letter")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Pattern(regexp = ".*[A-Z].*", message = "Last name must have at least 1 uppercase letter")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).+$",
            message = "Password must have at least 1 letter and 1 number")
    private String password;
}