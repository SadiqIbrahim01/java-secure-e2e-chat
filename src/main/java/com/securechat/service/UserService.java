package com.securechat.service;

import com.securechat.dto.AuthResponseDto;
import com.securechat.dto.LoginRequestDto;
import com.securechat.dto.RegisterRequestDto;

public interface UserService {
    AuthResponseDto register(RegisterRequestDto request);
    AuthResponseDto login(LoginRequestDto request);
}
