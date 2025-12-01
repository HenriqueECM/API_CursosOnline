package com.api.cursosonline.dto;

import com.api.cursosonline.dto.aluno.AlunosSimplesResponseDto;
import com.api.cursosonline.model.Curso;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class CursoMapper {
    private final ModuloMapper moduloMapper;

    public Curso toEntity(CursoRequestDto request) {
        return new Curso(
                request.nome(),
                request.descricao()
        );
    }

    public CursoResponseDto toResponse(Curso curso) {
        return new CursoResponseDto(
                curso.getId(),
                curso.getNome(),
                curso.getDescricao(),
                curso.getModulos().stream().map(moduloMapper::toResponse).toList(),
                curso.getAlunos()
                        .stream()
                        .map(a -> new AlunosSimplesResponseDto(a.getId(), a.getNome(), a.getEmail()))
                        .toList()
        );
    }
}
