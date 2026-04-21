package com.securechat.service.impl;

import com.securechat.common.util.JwtUtil;
import com.securechat.dto.AuthResponseDto;
import com.securechat.dto.LoginRequestDto;
import com.securechat.dto.RegisterRequestDto;
import com.securechat.entity.User;
import com.securechat.repository.UserRepository;
import com.securechat.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponseDto register(RegisterRequestDto request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username is already in use");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        User savedUser = userRepository.save(user);
        String token = jwtUtil.generateToken(savedUser.getUsername(), savedUser.getId());
        return AuthResponseDto.builder()
                .token(token)
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .userId(savedUser.getId())
                .build();
    }

    @Override
    public AuthResponseDto login(LoginRequestDto request) {
        User user = userRepository.findByUsername(request.getUsernameOrEmail())
                .or(()-> userRepository.findByEmail(request.getUsernameOrEmail()))
                .orElseThrow(()-> new NoSuchElementException("Invalid Credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid Credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId());
        return AuthResponseDto.builder()
                .token(token)
                .username(user.getUsername())
                .email(user.getEmail())
                .userId(user.getId())
                .build();
    }
}
