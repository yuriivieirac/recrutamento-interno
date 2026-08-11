package com.pacto.recrutamento.dto;

import jakarta.validation.constraints.NotNull;

public record CandidaturaRequestDTO(

        @NotNull(message = "O usuário é obrigatório")
        Long usuarioId,

        @NotNull(message = "A vaga é obrigatória")
        Long vagaId

) {
}