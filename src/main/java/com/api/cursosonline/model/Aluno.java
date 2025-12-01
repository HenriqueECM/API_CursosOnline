package com.api.cursosonline.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String email;

    @OneToOne(mappedBy = "aluno")
    private Perfil perfil;

    @ManyToMany
    @JoinTable(
            name = "alunos_cursos",
            joinColumns = @JoinColumn(name = "id_aluno"),
            inverseJoinColumns = @JoinColumn(name = "id_cursos")
    )
    private List<Curso> cursos = new ArrayList<>();

    public Aluno(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }
}
