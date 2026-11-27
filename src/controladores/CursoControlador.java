package controladores;

import clases.Curso;
import clases.Prerrequisito;
import java.util.List;
import servicios.CursoService;

public class CursoControlador {

    private CursoService cursoService = new CursoService();

    public boolean registrarCurso(Curso curso) {
        return cursoService.registrar(curso);
    }

    public List<Curso> listarCursos() {
        return cursoService.listar();
    }

    public Curso buscarPorId(int idCurso) {
        return cursoService.buscarPorId(idCurso);
    }

    public Curso buscarPorCodigo(String codigo) {
        return cursoService.buscarPorCodigo(codigo);
    }

    public boolean actualizarCurso(Curso curso) {
        return cursoService.actualizar(curso);
    }

    public boolean eliminarCurso(String codigo) {
        return cursoService.eliminar(codigo);
    }

    public boolean agregarPrerrequisito(int idCurso, int idCursoRequisito) {
        return cursoService.agregarPrerrequisito(idCurso, idCursoRequisito);
    }

    public boolean quitarPrerrequisito(int idCurso, int idCursoRequisito) {
        return cursoService.quitarPrerrequisito(idCurso, idCursoRequisito);
    }

    public List<Prerrequisito> listarPrerrequisitos(int idCurso) {
        return cursoService.listarPrerrequisitos(idCurso);
    }

    public List<Curso> listarCursosRequisito(int idCurso) {
        return cursoService.listarCursosRequisito(idCurso);
    }

    public boolean cumplePrerrequisitos(int idCurso, List<Integer> idsCursosAprobados) {
        return cursoService.cumplePrerrequisitos(idCurso, idsCursosAprobados);
    }
}