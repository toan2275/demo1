package com.example.demo.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class UpdateUserRequest {

    @NotBlank
    private String username;

    @Email
    private String email;
}
