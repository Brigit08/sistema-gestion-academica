
import java.util.Date;

public class GeneradorConstancias {

    public Constancia generar(Estudiante estudiante,
                              int idConstancia,
                              String tipo,
                              String descripcion) {

        if (estudiante == null) {
            return null;
        }

        return new Constancia(
            idConstancia,
            estudiante.getCodigo(),
            tipo,
            new Date(),
            descripcion
        );
    }
}
