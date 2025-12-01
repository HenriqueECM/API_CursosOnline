package com.api.cursosonline.controller;

import com.api.cursosonline.dto.CursoRequestDto;
import com.api.cursosonline.dto.CursoResponseDto;
import com.api.cursosonline.dto.ModuloRequestDto;
import com.api.cursosonline.dto.ModuloResponseDto;
import com.api.cursosonline.service.CursoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@AllArgsConstructor
public class CursoController {
    private final CursoService service;

    @PostMapping
    public ResponseEntity<CursoResponseDto> criar (@RequestBody CursoRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<CursoResponseDto>> buscarTodos(){
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDto> buscarPorId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id));
    }

    @PostMapping("/{cursoId}/adicionar/{moduloId}")
    public ResponseEntity<CursoResponseDto> adicionarCurso(@PathVariable Long cursoId, @PathVariable Long moduloId){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.adicionarModulo(cursoId, moduloId));
    }

    @GetMapping("/{cursoId}/modulos")
    public ResponseEntity<List<ModuloResponseDto>> listarModulos (@PathVariable Long cursoId){
        return ResponseEntity.status(HttpStatus.OK).body(service.listarModulo(cursoId));
    }
}
