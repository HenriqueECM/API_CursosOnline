package com.api.cursosonline.dto;

import com.api.cursosonline.model.Modulo;
import org.springframework.stereotype.Component;

@Component
public class ModuloMapper {
    public Modulo toEntity (ModuloRequestDto request){
        return new Modulo(
                request.titulo(),
                request.cargaHoraria()
        );
    }

    public ModuloResponseDto toResponse (Modulo modulo){
        return new ModuloResponseDto(
                modulo.getId(),
                modulo.getTitulo(),
                modulo.getCargaHoraria()
        );
    }
}
