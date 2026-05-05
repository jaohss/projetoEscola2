package com.example.projetoescola.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.projetoescola.models.CategoriaCurso;

public interface CategoriaCursoRepository extends JpaRepository<CategoriaCurso,Long> {
    //Aula 7/04
    @Query("select cc from CategoriaCurso cc left join fetch cc.cursos c where cc.id = :id")
    CategoriaCurso findCategoriaFetchCurso(@Param("id") Long id);
    
}
