package com.pacto.recrutamento.dto;

import com.pacto.recrutamento.enums.StatusCandidatura;

import java.time.LocalDateTime;

public record CandidaturaResponseDTO(

        Long id,
        Long usuarioId,
        String nomeUsuario,
        Long vagaId,
        String tituloVaga,
        StatusCandidatura status,
        LocalDateTime dataCandidatura,
        String feedback

) {
}