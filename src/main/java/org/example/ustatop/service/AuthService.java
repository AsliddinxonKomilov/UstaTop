package org.example.ustatop.service;

import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.UserLoginDto;
import org.example.ustatop.dto.UserRegisterDto;
import org.example.ustatop.entity.User;
import org.example.ustatop.mapper.UserMapper;
import org.example.ustatop.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JwtService jwtService;

    public String register(UserRegisterDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Bu username allaqachon band qilingan!");
        }

        User user = userMapper.toEntity(dto);
        user.setEnabled(true);

        userRepository.save(user);

        return "Muvaffaqiyatli ro'yxatdan o'tdingiz!";
    }
    public String login(UserLoginDto dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Username yoki parol xato!"));
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Username yoki parol xato!");
        }
        return jwtService.generateToken(user.getUsername());
    }
}