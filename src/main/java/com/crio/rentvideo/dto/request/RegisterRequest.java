package com.crio.rentvideo.dto.request;

import com.crio.rentvideo.entity.enums.Role;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class RegisterRequest {
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6, max=100) private String password;
    @NotBlank private String firstName;
    @NotBlank private String lastName;
    private Role role;
}
