package com.api.cursosonline.dto.aluno;

import java.util.List;

public record AlunoResponseDto(
        Long id,
        String nome,
        String email,
        List<CursoSimplesResponseDto> cursos
) {
}
