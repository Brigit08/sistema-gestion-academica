package servicio;

import modelo.Constancia;
import modelo.Estudiante;

import java.util.Date;
import java.util.UUID;

public class GeneradorConstancias {

    public Constancia generar(Estudiante estudiante, String tipo) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        }
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar el tipo de constancia.");
        }

        String sufijo = UUID.randomUUID().toString().replace("-", "")
                .substring(0, 10).toUpperCase();
        String codigo = "UDH-" + sufijo;

        return new Constancia(0, estudiante.getCodigo(), tipo.trim(),
                new Date(), codigo);
    }

    public boolean codigoValido(String codigoVerificacion) {
        return codigoVerificacion != null
                && codigoVerificacion.matches("UDH-[A-F0-9]{10}");
    }
}
