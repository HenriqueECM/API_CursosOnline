package com.api.cursosonline.dto.aluno;

import com.api.cursosonline.model.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {
    public Aluno toEntity(AlunoRequestDto request) {
        return new Aluno(
                request.nome(),
                request.email()
        );
    }

    public AlunoResponseDto toResponse (Aluno aluno){
        return new AlunoResponseDto(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getCursos()
                        .stream()
                        .map(c -> new CursoSimplesResponseDto(c.getId(), c.getNome(), c.getDescricao()))
                        .toList()
        );
    }
}
