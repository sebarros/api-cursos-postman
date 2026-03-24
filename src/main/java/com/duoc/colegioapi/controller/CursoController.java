package com.duoc.colegioapi.controller;
import com.duoc.colegioapi.model.Curso;
import com.duoc.colegioapi.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Curso> listarCurso() {
        return cursoService.obtenerCursos();
    }

    @PostMapping
    public Curso agregarCurso(@Valid @RequestBody Curso curso) {
        return cursoService.guardarCurso(curso);
    }
}
