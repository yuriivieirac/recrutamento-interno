package com.pacto.recrutamento.dto;

import com.pacto.recrutamento.enums.StatusCandidatura;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AtualizarStatusCandidaturaDTO(

        @NotNull(message = "O status é obrigatório")
        StatusCandidatura status,

        @Size(max = 1000, message = "O feedback deve ter no máximo 1000 caracteres")
        String feedback

) {
}