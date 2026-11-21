
import java.util.ArrayList;
import java.util.List;

public class ConstanciaControlador {

    private List<Constancia> constancias;
    private List<Estudiante> estudiantes;
    private GeneradorConstancias generador;

    public ConstanciaControlador(List<Constancia> constancias,
                                 List<Estudiante> estudiantes) {
        this.constancias = constancias;
        this.estudiantes = estudiantes;
        this.generador = new GeneradorConstancias();
    }

    public String emitirConstancia(String codigoEstudiante,
                                   String tipo,
                                   String descripcion) {

        Estudiante estudianteEncontrado = null;

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getCodigo().equals(codigoEstudiante)) {
                estudianteEncontrado = estudiante;
                break;
            }
        }

        if (estudianteEncontrado == null) {
            return "No se encontró al estudiante.";
        }

        int nuevoId = constancias.size() + 1;

        Constancia nueva = generador.generar(
            estudianteEncontrado, nuevoId, tipo, descripcion
        );

        constancias.add(nueva);

        return "Constancia emitida correctamente.";
    }

    public List<Constancia> listarConstancias() {
        return constancias;
    }

    public List<Constancia> buscarPorEstudiante(String codigoEstudiante) {
        List<Constancia> resultado = new ArrayList<>();

        for (Constancia constancia : constancias) {
            if (constancia.getCodigoEstudiante().equals(codigoEstudiante)) {
                resultado.add(constancia);
            }
        }

        return resultado;
    }
}
