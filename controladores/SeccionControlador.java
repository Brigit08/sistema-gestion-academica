
import java.util.ArrayList;
import java.util.List;

public class SeccionControlador {

    private List<Seccion> secciones;

    public SeccionControlador(List<Seccion> secciones) {
        this.secciones = secciones;
    }

    public String registrarSeccion(Seccion nuevaSeccion) {

        for (Seccion seccion : secciones) {
            if (seccion.getIdSeccion() == nuevaSeccion.getIdSeccion()
                || seccion.getCodigoSeccion().equalsIgnoreCase(
                    nuevaSeccion.getCodigoSeccion())) {
                return "La sección ya existe.";
            }
        }

        if (nuevaSeccion.getCupoMaximo() <= 0
            || nuevaSeccion.getCupoOcupado() < 0
            || nuevaSeccion.getCupoOcupado() > nuevaSeccion.getCupoMaximo()) {
            return "Los cupos de la sección no son válidos.";
        }

        secciones.add(nuevaSeccion);
        return "Sección registrada correctamente.";
    }

    public List<Seccion> listarSecciones() {
        return secciones;
    }

    public Seccion buscarPorId(int idSeccion) {
        for (Seccion seccion : secciones) {
            if (seccion.getIdSeccion() == idSeccion) {
                return seccion;
            }
        }

        return null;
    }

    public List<Seccion> listarPorCurso(int idCurso) {
        List<Seccion> resultado = new ArrayList<>();

        for (Seccion seccion : secciones) {
            if (seccion.getIdCurso() == idCurso) {
                resultado.add(seccion);
            }
        }

        return resultado;
    }

    public String liberarCupo(int idSeccion) {
        Seccion seccion = buscarPorId(idSeccion);

        if (seccion == null) {
            return "No se encontró la sección.";
        }

        if (seccion.getCupoOcupado() == 0) {
            return "La sección no tiene cupos ocupados.";
        }

        seccion.setCupoOcupado(seccion.getCupoOcupado() - 1);
        return "Cupo liberado correctamente.";
    }
}
