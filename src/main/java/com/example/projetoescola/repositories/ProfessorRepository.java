package com.example.projetoescola.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projetoescola.models.Professor;
import java.util.List;


public interface ProfessorRepository extends JpaRepository<Professor,Long> {
    List<Professor> findBySalarioGreaterThan(Double salario);
    List<Professor> findBySalarioLessThanEqual(Double salario);
    List<Professor> findByNomeLike(String nome);
    
}
