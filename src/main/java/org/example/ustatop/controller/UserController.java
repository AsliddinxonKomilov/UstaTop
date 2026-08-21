package org.example.ustatop.controller;
import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.UserResponseDto;
import org.example.ustatop.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getMyProfile(Principal principal) {
        String username = principal.getName();
        UserResponseDto profile = userService.getMyProfile(username);
        return ResponseEntity.ok(profile);
    }
}
