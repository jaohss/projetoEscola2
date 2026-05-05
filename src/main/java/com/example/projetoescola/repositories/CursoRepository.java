package com.example.projetoescola.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projetoescola.models.Curso;

public interface CursoRepository extends JpaRepository<Curso,Long> {
    List<Curso> findByNomeLike(String nome); // busca cursos onde o nome é igual ou começa com o valor da variavel definida
    List<Curso> findByCargaHorariaGreaterThanEqual(Integer cargaHoraria); //busca cursos com carga horaria maior ou igual a N
}
