package com.example.projetoescola.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.projetoescola.dtos.InserirCursoDTO;
import com.example.projetoescola.models.Curso;
import com.example.projetoescola.services.CursoService;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.projetoescola.dtos.CursoDTO;



@RestController
@RequestMapping("/curso")
public class CursoController {
    @Autowired
    private CursoService cursoService;

    @GetMapping()
    public List<CursoDTO> obterTodos() {
        return cursoService.buscarTodos();
    }

    @GetMapping("/{id}")
    public CursoDTO obterPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id);
    }
    
    

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Curso salvar(@RequestBody InserirCursoDTO cursoDTO){
        return cursoService.salvar(cursoDTO);
    }
    
}
