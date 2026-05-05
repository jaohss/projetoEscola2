package com.example.projetoescola.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projetoescola.dtos.CategoriaCursoDTO;
import com.example.projetoescola.dtos.CursoDTO;
import com.example.projetoescola.dtos.InserirCursoDTO;
import com.example.projetoescola.exceptions.RegraNegocioException;
import com.example.projetoescola.models.CategoriaCurso;
import com.example.projetoescola.models.Curso;
import com.example.projetoescola.repositories.CategoriaCursoRepository;
import com.example.projetoescola.repositories.CursoRepository;

@Service
public class CursoServiceImpl implements  CursoService {

    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private CategoriaCursoRepository categoriaCursoRepository;

    @Override
    public Curso salvar(InserirCursoDTO cursoDTO) {
        CategoriaCurso categ = categoriaCursoRepository.findById(cursoDTO.getCategoriaCursoId()).orElseThrow(() -> new RegraNegocioException("Categoria de curso não encontrada"));

        Curso curso = Curso.builder().nome(cursoDTO.getNome()).cargaHoraria(cursoDTO.getCargaHoraria()).categoriaCurso(categ).build();

        return cursoRepository.save(curso);
    }

    @Override
public List<CursoDTO> buscarTodos(){
    List<Curso> cursos = cursoRepository.findAll();
    return cursos.stream().map((Curso c) -> {
        return CursoDTO.builder()
            .id(c.getId())
            .nome(c.getNome())
            .cargaHoraria(c.getCargaHoraria())
            .categoriaCurso(
                CategoriaCursoDTO.builder()
                    .id(c.getCategoriaCurso().getId())
                    .nome(c.getCategoriaCurso().getNome())
                    .build()
            )
            .build();
    }).toList();
}
        

    @Override
    public CursoDTO buscarPorId(Long id){
        Curso curso = cursoRepository.findById(id).orElseThrow(() -> new RegraNegocioException("Curso não encontrado"));

        return CursoDTO.builder()
            .id(curso.getId())
            .nome(curso.getNome())
            .cargaHoraria(curso.getCargaHoraria())
            .categoriaCurso(
                CategoriaCursoDTO.builder()
                        .id(curso.getCategoriaCurso().getId())
                    .nome(curso.getCategoriaCurso().getNome())
                        .build())
            .build();
            }      
}     



    

