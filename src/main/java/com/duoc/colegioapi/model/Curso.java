package com.duoc.colegioapi.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Curso {
    @NotNull
    private Integer id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String docente;

    @NotNull
    private Integer horas;

    public Curso() {
    }

    public Curso(Integer id, String nombre, String docente, Integer horas) {
        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
        this.horas = horas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public Integer getHoras() {
        return horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
    }
}
