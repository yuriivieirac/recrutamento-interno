package com.pacto.recrutamento.dto;

import com.pacto.recrutamento.enums.StatusVaga;

import java.time.LocalDateTime;

public record VagaResponseDTO(

        Long id,
        String titulo,
        String descricao,
        String requisitos,
        String departamento,
        StatusVaga status,
        LocalDateTime dataCriacao

) {
}