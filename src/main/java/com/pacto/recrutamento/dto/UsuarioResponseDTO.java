package com.pacto.recrutamento.dto;

import com.pacto.recrutamento.enums.UserRole;

public record UsuarioResponseDTO(

        Long id,
        String nome,
        String email,
        String cargo,
        Integer tempoEmpresa,
        UserRole role

) {
}