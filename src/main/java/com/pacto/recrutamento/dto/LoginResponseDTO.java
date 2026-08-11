package com.pacto.recrutamento.dto;

public record LoginResponseDTO(
        Long id,
        String nome,
        String email,
        String role
) {
}