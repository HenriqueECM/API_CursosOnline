package com.api.cursosonline.dto;

import com.api.cursosonline.dto.aluno.AlunosSimplesResponseDto;

import java.util.List;

public record CursoResponseDto(
        Long id,
        String nome,
        String descricao,
        List<ModuloResponseDto> modulos,
        List<AlunosSimplesResponseDto> alunos
) {
}
