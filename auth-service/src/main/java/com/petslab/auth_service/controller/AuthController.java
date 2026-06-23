package com.petslab.auth_service.controller;

import org.springframework.web.bind.annotation.*;

import com.petslab.auth_service.dto.LoginRequest;
import com.petslab.auth_service.dto.LoginResponse;
import com.petslab.auth_service.service.UsuarioService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return usuarioService.login(request);
    }
}