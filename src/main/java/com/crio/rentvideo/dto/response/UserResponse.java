package com.crio.rentvideo.dto.response;

import com.crio.rentvideo.entity.enums.Role;
import lombok.*;

@Getter @Setter @AllArgsConstructor
public class UserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
}