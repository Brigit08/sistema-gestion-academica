
import java.util.ArrayList;
import java.util.List;

public class CursoControlador {

    private List<Curso> cursos;

    public CursoControlador(List<Curso> cursos) {
        this.cursos = cursos;
    }

    public String registrarCurso(Curso nuevoCurso) {

        for (Curso curso : cursos) {
            if (curso.getIdCurso() == nuevoCurso.getIdCurso()
                || curso.getCodigo().equalsIgnoreCase(nuevoCurso.getCodigo())) {
                return "El curso o su código ya existe.";
            }
        }

        cursos.add(nuevoCurso);
        return "Curso registrado correctamente.";
    }

    public List<Curso> listarCursos() {
        return cursos;
    }

    public Curso buscarPorId(int idCurso) {
        for (Curso curso : cursos) {
            if (curso.getIdCurso() == idCurso) {
                return curso;
            }
        }

        return null;
    }

    public Curso buscarPorCodigo(String codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodigo().equalsIgnoreCase(codigo)) {
                return curso;
            }
        }

        return null;
    }

    public List<Curso> listarPorCarrera(int idCarrera) {
        List<Curso> resultado = new ArrayList<>();

        for (Curso curso : cursos) {
            if (curso.getIdCarrera() == idCarrera) {
                resultado.add(curso);
            }
        }

        return resultado;
    }
}
