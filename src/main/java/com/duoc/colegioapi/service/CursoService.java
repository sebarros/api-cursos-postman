package com.duoc.colegioapi.service;
import com.duoc.colegioapi.model.Curso;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService {
    private List<Curso> listarCursos = new ArrayList<>();

    public CursoService() {
        listarCursos.add(new Curso(1, "ABC", "Seba", 2));
    }

    public List<Curso> obtenerCursos() {
        return listarCursos;
    }

    public Curso guardarCurso(Curso curso) {
        listarCursos.add(curso);
        return curso;
    }
}
