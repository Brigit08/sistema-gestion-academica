package servicio;

import modelo.HistorialNota;
import modelo.Nota;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Guarda cada modificación de una nota con el valor anterior, el nuevo,
 * el responsable y el motivo. Ningún cambio queda sin registro.
 */
public class AuditoriaNotas {

    private final List<HistorialNota> historial = new ArrayList<>();
    private int siguienteId = 1;

    public synchronized HistorialNota registrarCambio(Nota nota, double valorAnterior,
                                                      double valorNuevo, int idUsuario,
                                                      String motivo) {
        if (nota == null) {
            throw new IllegalArgumentException("La nota no puede ser nula.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Todo cambio de nota necesita un motivo.");
        }

        HistorialNota registro = new HistorialNota();
        registro.setIdHistorial(siguienteId++);
        registro.setIdNota(nota.getIdNota());
        registro.setValorAnterior(valorAnterior);
        registro.setValorNuevo(valorNuevo);
        registro.setIdUsuario(idUsuario);
        registro.setFechaCambio(new Date());
        registro.setMotivo(motivo.trim());
        historial.add(registro);
        return registro;
    }

    public synchronized List<HistorialNota> historialPorNota(int idNota) {
        List<HistorialNota> resultado = new ArrayList<>();
        for (HistorialNota registro : historial) {
            if (registro.getIdNota() == idNota) {
                resultado.add(registro);
            }
        }
        return resultado;
    }

    public synchronized List<HistorialNota> historialCompleto() {
        return new ArrayList<>(historial);
    }
}
