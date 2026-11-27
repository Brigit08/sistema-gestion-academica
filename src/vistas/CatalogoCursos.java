package vistas;

import clases.Curso;
import clases.Prerrequisito;

import java.util.ArrayList;
import java.util.List;

public class CatalogoCursos {

    private List<Curso> cursos = new ArrayList<>();
    private List<Prerrequisito> prerrequisitos = new ArrayList<>();

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = (cursos != null) ? cursos : new ArrayList<>();
    }

    public List<Prerrequisito> getPrerrequisitos() {
        return prerrequisitos;
    }

    public void setPrerrequisitos(List<Prerrequisito> prerrequisitos) {
        this.prerrequisitos = (prerrequisitos != null) ? prerrequisitos : new ArrayList<>();
    }
}