package com.api.cursosonline.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Modulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private Long cargaHoraria;

    @ManyToOne
    @JoinColumn(name = "id_cursos")
    private Curso cursos;

    public Modulo(String titulo, Long cargaHoraria) {
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
    }
}
