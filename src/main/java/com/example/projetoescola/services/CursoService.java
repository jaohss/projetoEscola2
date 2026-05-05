package com.example.projetoescola.services;

import java.util.List;

import com.example.projetoescola.dtos.CursoDTO;
import com.example.projetoescola.dtos.InserirCursoDTO;
import com.example.projetoescola.models.Curso;

public interface CursoService {
    Curso salvar(InserirCursoDTO cursoDTO);
    List<CursoDTO> buscarTodos();
    CursoDTO buscarPorId(Long id);
    
}
