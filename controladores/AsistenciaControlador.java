
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AsistenciaControlador {

    private List<Asistencia> asistencias;

    public AsistenciaControlador(List<Asistencia> asistencias) {
        this.asistencias = asistencias;
    }

    public String registrarAsistencia(String codigoEstudiante,
                                      int idSeccion,
                                      String estado,
                                      String observacion) {

        if (codigoEstudiante == null || codigoEstudiante.trim().isEmpty()) {
            return "Debe ingresar el código del estudiante.";
        }

        if (estado == null || estado.trim().isEmpty()) {
            return "Debe ingresar el estado de asistencia.";
        }

        int nuevoId = asistencias.size() + 1;

        Asistencia nueva = new Asistencia(
            nuevoId, codigoEstudiante, idSeccion,
            new Date(), estado, observacion
        );

        asistencias.add(nueva);

        return "Asistencia registrada correctamente.";
    }

    public List<Asistencia> listarAsistencias() {
        return asistencias;
    }

    public List<Asistencia> buscarPorEstudiante(String codigoEstudiante) {
        List<Asistencia> resultado = new ArrayList<>();

        for (Asistencia asistencia : asistencias) {
            if (asistencia.getCodigoEstudiante().equals(codigoEstudiante)) {
                resultado.add(asistencia);
            }
        }

        return resultado;
    }

    public List<Asistencia> buscarPorSeccion(int idSeccion) {
        List<Asistencia> resultado = new ArrayList<>();

        for (Asistencia asistencia : asistencias) {
            if (asistencia.getIdSeccion() == idSeccion) {
                resultado.add(asistencia);
            }
        }

        return resultado;
    }

    public String modificarEstado(int idAsistencia, String nuevoEstado) {
        for (Asistencia asistencia : asistencias) {
            if (asistencia.getIdAsistencia() == idAsistencia) {
                asistencia.setEstado(nuevoEstado);
                return "Asistencia actualizada correctamente.";
            }
        }

        return "No se encontró la asistencia.";
    }
}
