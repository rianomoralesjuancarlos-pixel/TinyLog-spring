package com.sena.tinylog.services;

import com.sena.tinylog.dtos.auth.LoginRequestDto;
import com.sena.tinylog.dtos.auth.LoginResponseDto;

public interface AuthService {

    // Autenticar al usuario y generar el token JWT
    LoginResponseDto login(LoginRequestDto dto);
}
