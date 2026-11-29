package servicio;

import modelo.ReglaAcademica;

import java.util.List;

/**
 * Resuelve las reglas académicas configuradas para cada facultad.
 * Si una facultad no define una regla, se aplica el valor por defecto.
 */
public class MotorReglasAcademicas {

    public static final String MAX_CREDITOS_REGULAR = "MAX_CREDITOS_REGULAR";
    public static final String MAX_CREDITOS_ALTO_RENDIMIENTO = "MAX_CREDITOS_ALTO_RENDIMIENTO";
    public static final String PROMEDIO_MINIMO_BONO = "PROMEDIO_MINIMO_BONO";
    public static final String NOTA_MINIMA_APROBATORIA = "NOTA_MINIMA_APROBATORIA";
    public static final String ASISTENCIA_MINIMA = "ASISTENCIA_MINIMA";

    private final List<ReglaAcademica> reglas;

    public MotorReglasAcademicas(List<ReglaAcademica> reglas) {
        this.reglas = reglas;
    }

    public double valor(int idFacultad, String tipo, double porDefecto) {
        double valor = porDefecto;
        if (reglas == null || tipo == null) {
            return valor;
        }
        for (ReglaAcademica regla : reglas) {
            if (regla.getIdFacultad() == idFacultad
                    && regla.getTipo() != null
                    && regla.getTipo().equalsIgnoreCase(tipo)
                    && regla.getValor() != null) {
                valor = regla.getValor();
            }
        }
        return valor;
    }

    public int maximoCreditos(int idFacultad, double promedio) {
        double minimoBono = valor(idFacultad, PROMEDIO_MINIMO_BONO, 14.0);
        if (promedio >= minimoBono) {
            return (int) valor(idFacultad, MAX_CREDITOS_ALTO_RENDIMIENTO, 26);
        }
        return (int) valor(idFacultad, MAX_CREDITOS_REGULAR, 22);
    }

    public boolean permiteCreditos(int idFacultad, double promedio,
                                   int creditosActuales, int creditosNuevos) {
        return creditosActuales + creditosNuevos <= maximoCreditos(idFacultad, promedio);
    }

    public double notaMinimaAprobatoria(int idFacultad) {
        return valor(idFacultad, NOTA_MINIMA_APROBATORIA, 11.0);
    }

    public double asistenciaMinima(int idFacultad) {
        return valor(idFacultad, ASISTENCIA_MINIMA, 75.0);
    }
}
