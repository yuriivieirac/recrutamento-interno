package com.pacto.recrutamento.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome deve possuir no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "Informe um e-mail válido")
        @Size(max = 150, message = "O e-mail deve possuir no máximo 150 caracteres")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, max = 10, message = "A senha deve possuir entre 6 e 10 caracteres")
        String senha,

        @Size(max = 100, message = "O cargo deve possuir no máximo 100 caracteres")
        String cargo,

        @Min(value = 0, message = "O tempo de empresa não pode ser negativo")
        Integer tempoEmpresa

) {
}