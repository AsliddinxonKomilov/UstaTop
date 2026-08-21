package org.example.ustatop.controller;

import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.UserLoginDto;
import org.example.ustatop.dto.UserRegisterDto;
import org.example.ustatop.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserRegisterDto dto) {
        String response = authService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDto dto) {
        String token = authService.login(dto);
        return ResponseEntity.ok(token);
    }
}