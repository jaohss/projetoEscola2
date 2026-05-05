package com.example.projetoescola.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //gera automaticamente Getters, setters, toString(), equals(), hashCode()
@NoArgsConstructor //Cria um construtor vazio
@AllArgsConstructor //Cria um constrituro com todos os atributos
@Builder //Permite criar objetos de forma mais elegante
@Entity //Define que a classe representa uma tabela no BD
public class CategoriaCurso {
    @Id //Define chave primária
    @GeneratedValue(strategy= GenerationType.IDENTITY) //ID será gerado automaticamente
    private Long id;
    private String nome;
    @OneToMany(mappedBy= "categoriaCurso") // uma categoria tem varios cursos
    @JsonIgnore
    private List<Curso> cursos;
    
}
