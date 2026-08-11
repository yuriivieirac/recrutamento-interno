package com.pacto.recrutamento.controller;

import com.pacto.recrutamento.dto.LoginRequestDTO;
import com.pacto.recrutamento.dto.LoginResponseDTO;
import com.pacto.recrutamento.entity.Usuario;
import com.pacto.recrutamento.exception.ExceptionNegocio;
import com.pacto.recrutamento.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UsuarioService usuarioService,
            PasswordEncoder passwordEncoder) {

        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(
            @Valid @RequestBody LoginRequestDTO dto) {

        Usuario usuario = usuarioService.buscarPorEmail(dto.email());

        if (!passwordEncoder.matches(dto.senha(), usuario.getSenha())) {
            throw new ExceptionNegocio("Email ou senha inválidos!");
        }

        return new LoginResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getRole().name()
        );
    }
}