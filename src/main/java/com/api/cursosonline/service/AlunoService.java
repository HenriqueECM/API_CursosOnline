package com.api.cursosonline.service;

import com.api.cursosonline.dto.aluno.AlunoRequestDto;
import com.api.cursosonline.dto.aluno.AlunoResponseDto;
import com.api.cursosonline.dto.aluno.AlunoMapper;
import com.api.cursosonline.model.Aluno;
import com.api.cursosonline.model.Curso;
import com.api.cursosonline.repository.AlunoRepository;
import com.api.cursosonline.repository.CursoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AlunoService {
    private final AlunoRepository repository;
    private final AlunoMapper mapper;
    private final CursoRepository cursoRepository;

    public AlunoResponseDto criar(AlunoRequestDto request) {
        if (repository.existsByNome(request.nome())){
            throw new RuntimeException("O aluno já existe.");
        }

        Aluno aluno = mapper.toEntity(request);

        return mapper.toResponse(repository.save(aluno));
    }

    public List<AlunoResponseDto> buscarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public AlunoResponseDto buscarPorId(Long id) {
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("O aluno não existe."));

        return mapper.toResponse(aluno);
    }

    public AlunoResponseDto matricular(Long alunoId, Long cursoId) {
        Aluno aluno = repository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("O aluno não existe."));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("O curso não existe."));

        if (aluno.getCursos().contains(curso)){
            throw new RuntimeException("O aluno já está matriculado neste curso.");
        }

        aluno.getCursos().add(curso);

        return mapper.toResponse(repository.save(aluno));
    }

    public void removerMatricula(Long alunoId, Long cursoId) {
        Aluno aluno = repository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("O aluno não existe."));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("O curso não existe."));

        aluno.getCursos().remove(curso);
    }
}
