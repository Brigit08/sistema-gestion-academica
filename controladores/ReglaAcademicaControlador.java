
import java.util.List;

public class ReglaAcademicaControlador {

    private List<ReglaAcademica> reglas;

    public ReglaAcademicaControlador(List<ReglaAcademica> reglas) {
        this.reglas = reglas;
    }

    public String registrarRegla(ReglaAcademica nuevaRegla) {

        for (ReglaAcademica regla : reglas) {
            if (regla.getIdRegla() == nuevaRegla.getIdRegla()
                || regla.getNombre().equalsIgnoreCase(nuevaRegla.getNombre())) {
                return "La regla ya existe.";
            }
        }

        reglas.add(nuevaRegla);
        return "Regla académica registrada correctamente.";
    }

    public List<ReglaAcademica> listarReglas() {
        return reglas;
    }

    public ReglaAcademica buscarPorId(int idRegla) {
        for (ReglaAcademica regla : reglas) {
            if (regla.getIdRegla() == idRegla) {
                return regla;
            }
        }

        return null;
    }

    public String cambiarEstado(int idRegla, boolean activa) {
        ReglaAcademica regla = buscarPorId(idRegla);

        if (regla == null) {
            return "No se encontró la regla académica.";
        }

        regla.setActiva(activa);
        return "Estado de la regla actualizado correctamente.";
    }

    public String modificarValor(int idRegla, double nuevoValor) {
        ReglaAcademica regla = buscarPorId(idRegla);

        if (regla == null) {
            return "No se encontró la regla académica.";
        }

        if (nuevoValor < 0) {
            return "El valor no puede ser negativo.";
        }

        regla.setValor(nuevoValor);
        return "Valor de la regla actualizado correctamente.";
    }
}
