package com.api.cursosonline.service;

import com.api.cursosonline.dto.*;
import com.api.cursosonline.model.Curso;
import com.api.cursosonline.model.Modulo;
import com.api.cursosonline.repository.CursoRepository;
import com.api.cursosonline.repository.ModuloRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CursoService {
    private final CursoRepository repository;
    private final CursoMapper mapper;
    private final ModuloMapper moduloMapper;
    private final ModuloRepository moduloRepository;

    public CursoResponseDto criar(CursoRequestDto request) {
        if (repository.existsByNome(request.nome())){
            throw new RuntimeException("O curso já existe no sistema.");
        }

        Curso curso = mapper.toEntity(request);

        return mapper.toResponse(repository.save(curso));
    }

    public List<CursoResponseDto> buscarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public CursoResponseDto buscarPorId(Long id) {
        Curso curso = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Curso não existe."));

        return mapper.toResponse(curso);
    }

    public CursoResponseDto adicionarModulo(Long cursoId, Long moduloId) {
        Curso curso = repository.findById(cursoId)
                .orElseThrow(()-> new RuntimeException("Curso não existe."));

        Modulo modulo = moduloRepository.findById(moduloId)
                        .orElseThrow(()-> new RuntimeException("Modulo nao existe"));

        curso.getModulos().add(modulo);
        modulo.setCursos(curso);

        return mapper.toResponse(repository.save(curso));
    }

    public List<ModuloResponseDto> listarModulo(Long cursoId) {
        Curso curso = repository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso não existe."));

        return curso.getModulos()
                .stream()
                .map(moduloMapper::toResponse)
                .toList();
    }
}
