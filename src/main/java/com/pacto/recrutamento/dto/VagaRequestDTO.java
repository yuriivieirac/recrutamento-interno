package com.pacto.recrutamento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VagaRequestDTO(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String titulo,

        @NotBlank(message = "A descrição é obrigatória")
        String descricao,

        @NotBlank(message = "Os requisitos são obrigatórios")
        String requisitos,

        @Size(max = 100, message = "O departamento deve ter no máximo 100 caracteres")
        String departamento

) {
}