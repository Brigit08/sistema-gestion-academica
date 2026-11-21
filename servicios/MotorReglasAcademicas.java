
import java.util.List;

public class MotorReglasAcademicas {

    public double obtenerValorRegla(String nombre,
                                    List<ReglaAcademica> reglas) {

        for (ReglaAcademica regla : reglas) {

            if (regla.getNombre().equalsIgnoreCase(nombre)
                && regla.isActiva()) {

                return regla.getValor();
            }
        }

        return -1;
    }

    public boolean validarCreditos(int creditos,
                                   List<ReglaAcademica> reglas) {

        double maximo = obtenerValorRegla(
            "MAX_CREDITOS", reglas
        );

        if (maximo == -1) {
            return true;
        }

        return creditos <= maximo;
    }

    public boolean validarNota(double nota,
                               List<ReglaAcademica> reglas) {

        double minima = obtenerValorRegla(
            "NOTA_MINIMA", reglas
        );

        if (minima == -1) {
            return true;
        }

        return nota >= minima;
    }
}
