package servicios;

import clases.Curso;
import clases.Prerrequisito;
import vistas.CatalogoCursos;

import java.util.ArrayList;
import java.util.List;

public class CursoService {

    private CatalogoCursos catalogo = new CatalogoCursos();

    public boolean registrar(Curso curso) {
        if (curso == null || curso.getCodigo() == null || curso.getCodigo().isBlank()) {
            return false;
        }
        if (buscarPorCodigo(curso.getCodigo()) != null || buscarPorId(curso.getIdCurso()) != null) {
            return false;
        }
        catalogo.getCursos().add(curso);
        return true;
    }

    public List<Curso> listar() {
        return new ArrayList<>(catalogo.getCursos());
    }

    public Curso buscarPorId(int idCurso) {
        for (Curso c : catalogo.getCursos()) {
            if (c.getIdCurso() == idCurso) {
                return c;
            }
        }
        return null;
    }

    public Curso buscarPorCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Curso c : catalogo.getCursos()) {
            if (codigo.equalsIgnoreCase(c.getCodigo())) {
                return c;
            }
        }
        return null;
    }

    public boolean actualizar(Curso actualizado) {
        if (actualizado == null) {
            return false;
        }
        Curso actual = buscarPorId(actualizado.getIdCurso());
        if (actual == null) {
            actual = buscarPorCodigo(actualizado.getCodigo());
        }
        if (actual == null) {
            return false;
        }

        actual.setCodigo(actualizado.getCodigo());
        actual.setNombre(actualizado.getNombre());
        actual.setCreditos(actualizado.getCreditos());
        actual.setCiclo(actualizado.getCiclo());
        actual.setIdCarrera(actualizado.getIdCarrera());
        return true;
    }

    public boolean eliminar(String codigo) {
        Curso encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            return false;
        }
        int idEliminado = encontrado.getIdCurso();
        catalogo.getPrerrequisitos().removeIf(
                p -> p.getIdCurso() == idEliminado || p.getIdCursoRequisito() == idEliminado
        );
        return catalogo.getCursos().remove(encontrado);
    }

    public boolean agregarPrerrequisito(int idCurso, int idCursoRequisito) {
        if (idCurso == idCursoRequisito) {
            return false;
        }
        if (buscarPorId(idCurso) == null || buscarPorId(idCursoRequisito) == null) {
            return false;
        }
        for (Prerrequisito p : catalogo.getPrerrequisitos()) {
            if (p.getIdCurso() == idCurso && p.getIdCursoRequisito() == idCursoRequisito) {
                return false;
            }
        }
        catalogo.getPrerrequisitos().add(new Prerrequisito(idCurso, idCursoRequisito));
        return true;
    }

    public boolean quitarPrerrequisito(int idCurso, int idCursoRequisito) {
        return catalogo.getPrerrequisitos().removeIf(
                p -> p.getIdCurso() == idCurso && p.getIdCursoRequisito() == idCursoRequisito
        );
    }

    public List<Prerrequisito> listarPrerrequisitos(int idCurso) {
        List<Prerrequisito> resultado = new ArrayList<>();
        for (Prerrequisito p : catalogo.getPrerrequisitos()) {
            if (p.getIdCurso() == idCurso) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Curso> listarCursosRequisito(int idCurso) {
        List<Curso> requisitos = new ArrayList<>();
        for (Prerrequisito p : catalogo.getPrerrequisitos()) {
            if (p.getIdCurso() == idCurso) {
                Curso req = buscarPorId(p.getIdCursoRequisito());
                if (req != null) {
                    requisitos.add(req);
                }
            }
        }
        return requisitos;
    }

    public boolean cumplePrerrequisitos(int idCurso, List<Integer> idsCursosAprobados) {
        List<Prerrequisito> requeridos = listarPrerrequisitos(idCurso);
        if (requeridos.isEmpty()) {
            return true;
        }
        if (idsCursosAprobados == null) {
            return false;
        }
        for (Prerrequisito req : requeridos) {
            if (!idsCursosAprobados.contains(req.getIdCursoRequisito())) {
                return false;
            }
        }
        return true;
    }
}