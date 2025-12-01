package com.api.cursosonline.controller;

import com.api.cursosonline.dto.aluno.AlunoRequestDto;
import com.api.cursosonline.dto.aluno.AlunoResponseDto;
import com.api.cursosonline.service.AlunoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/alunos")
public class AlunoController {
    private final AlunoService service;

    @PostMapping
    public ResponseEntity<AlunoResponseDto> criar (@RequestBody @Valid AlunoRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<AlunoResponseDto>> buscarTodos (){
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> buscarPorId (@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id));
    }

    @PostMapping("/{alunoId}/matricular/{cursoId}")
    public ResponseEntity<AlunoResponseDto> matricular (@PathVariable Long alunoId, @PathVariable Long cursoId){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.matricular(alunoId, cursoId));
    }

    @DeleteMapping("/{alunoId}/matricular/{cursoId}")
    public ResponseEntity<Void> removerMatricula (@PathVariable Long alunoId, @PathVariable Long cursoId){
        service.removerMatricula(alunoId, cursoId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
