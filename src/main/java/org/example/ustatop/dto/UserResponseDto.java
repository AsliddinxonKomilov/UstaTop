package org.example.ustatop.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.ustatop.entity.Role;

import java.util.UUID;

@Getter
@Setter
public class UserResponseDto {
    private UUID id;
    private String fullName;
    private String username;
    private String phoneNumber;
    private String address;
    private Role role;
}