package controlador;

import modelo.Constancia;
import modelo.Estudiante;
import servicio.GeneradorConstancias;

import java.util.ArrayList;
import java.util.List;

public class ConstanciaControlador {

    private final List<Constancia> constancias;
    private final GeneradorConstancias generador;

    public ConstanciaControlador() {
        this(new ArrayList<>(), new GeneradorConstancias());
    }

    public ConstanciaControlador(List<Constancia> constancias,
                                 GeneradorConstancias generador) {
        this.constancias = constancias;
        this.generador = generador;
    }

    public String registrarConstancia(Estudiante estudiante, String tipo) {
        Constancia constancia = generador.generar(estudiante, tipo);
        constancia.setIdConstancia(constancias.size() + 1);
        constancias.add(constancia);
        return "Constancia registrada: " + constancia.getCodigoVerificacion();
    }

    public String registrarConstancia(String codigoEstudiante, String tipo) {
        Estudiante estudiante = new Estudiante(codigoEstudiante, "", "", "", "", 0, "ACTIVO");
        return registrarConstancia(estudiante, tipo);
    }

    public List<Constancia> listarConstancias() {
        return new ArrayList<>(constancias);
    }

    public Constancia buscarConstancia(int id) {
        for (Constancia constancia : constancias) {
            if (constancia.getIdConstancia() == id) {
                return constancia;
            }
        }
        return null;
    }

    public boolean verificarCodigo(String codigo) {
        return generador.codigoValido(codigo);
    }
}
