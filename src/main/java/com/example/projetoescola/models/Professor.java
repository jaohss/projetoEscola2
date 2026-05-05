package com.example.projetoescola.models;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Professor {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=200)
    private String nome;
    @Column(nullable=false)
    private Double salario;

    //aula 7/04
    @ManyToMany()
    @JoinTable(name="professor_curso", joinColumns={@JoinColumn(name="professor_id")}, inverseJoinColumns= {@JoinColumn(name="curso_id")})
    private List<Curso> cursos;


    
}
