
import java.util.ArrayList;
import java.util.List;

public class EstudianteControlador {

    private List<Estudiante> estudiantes;

    public EstudianteControlador(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public String registrarEstudiante(Estudiante nuevoEstudiante) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getCodigo().equalsIgnoreCase(
                    nuevoEstudiante.getCodigo())) {
                return "El código del estudiante ya existe.";
            }

            if (estudiante.getDni().equals(nuevoEstudiante.getDni())) {
                return "El DNI ya está registrado.";
            }
        }

        estudiantes.add(nuevoEstudiante);
        return "Estudiante registrado correctamente.";
    }

    public List<Estudiante> listarEstudiantes() {
        return estudiantes;
    }

    public Estudiante buscarPorCodigo(String codigo) {

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getCodigo().equalsIgnoreCase(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    public List<Estudiante> buscarPorCarrera(int idCarrera) {

        List<Estudiante> resultado = new ArrayList<>();

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getIdCarrera() == idCarrera) {
                resultado.add(estudiante);
            }
        }

        return resultado;
    }
}
