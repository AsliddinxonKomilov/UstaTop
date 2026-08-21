package org.example.ustatop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.ustatop.entity.Role;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDto {
    @NotBlank(message = "Ism bo'sh bo'lmasligi kerak")
    private String fullName;
    @NotBlank(message = "Username bo'sh bo'lmasligi kerak")
    private String username;
    @NotBlank(message = "Parol bo'sh bo'lmasligi kerak")
    private String password;
    @NotBlank(message = "Telefon raqam bo'sh bo'lmasligi kerak")
    private String phoneNumber;
    @NotBlank(message = "Manzil bo'sh bo'lmasligi kerak")
    private String address;
    private Role role;
}
