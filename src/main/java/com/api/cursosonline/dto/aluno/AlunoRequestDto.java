package com.api.cursosonline.dto.aluno;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@Valid
public record AlunoRequestDto(
        @NotBlank(message = "O campo não pode ser null")
        String nome,

        @NotBlank(message = "O campo não pode ser null")
        String email
) {
}
