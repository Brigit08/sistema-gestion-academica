package controlador;

import modelo.HistorialNota;
import modelo.Nota;
import servicio.AuditoriaNotas;

import java.util.ArrayList;
import java.util.List;

public class NotaControlador {

    private final List<Nota> notas;
    private final AuditoriaNotas auditoria;
    private int siguienteId = 1;

    public NotaControlador() {
        this(new ArrayList<>(), new AuditoriaNotas());
    }

    public NotaControlador(List<Nota> notas, AuditoriaNotas auditoria) {
        this.notas = notas;
        this.auditoria = auditoria;
        for (Nota nota : notas) {
            siguienteId = Math.max(siguienteId, nota.getIdNota() + 1);
        }
    }

    public synchronized String registrarNota(int idNota, int idDetalle,
                                             String tipoEvaluacion,
                                             double valor, double peso) {
        if (valor < 0 || valor > 20 || peso <= 0) {
            return "La nota debe estar entre 0 y 20 y el peso debe ser positivo.";
        }
        if (buscarNota(idNota) != null) {
            return "Ya existe una nota con ese identificador.";
        }
        if (tipoEvaluacion == null || tipoEvaluacion.isBlank()) {
            return "Debe indicar el tipo de evaluación.";
        }

        notas.add(new Nota(idNota, idDetalle, tipoEvaluacion.trim(), valor, peso));
        siguienteId = Math.max(siguienteId, idNota + 1);
        return "Nota registrada correctamente.";
    }

    public List<Nota> listarNotas() {
        return new ArrayList<>(notas);
    }

    public Nota buscarNota(int idNota) {
        for (Nota nota : notas) {
            if (nota.getIdNota() == idNota) {
                return nota;
            }
        }
        return null;
    }

    public synchronized String modificarNota(int idNota, double nuevoValor,
                                             int idUsuario, String motivo) {
        Nota nota = buscarNota(idNota);
        if (nota == null) {
            return "No se encontró la nota.";
        }
        if (nuevoValor < 0 || nuevoValor > 20) {
            return "La nota debe estar entre 0 y 20.";
        }
        if (motivo == null || motivo.isBlank()) {
            return "Todo cambio de nota necesita un motivo.";
        }

        double valorAnterior = nota.getValor();
        nota.setValor(nuevoValor);
        auditoria.registrarCambio(nota, valorAnterior, nuevoValor, idUsuario, motivo);
        return "Nota modificada y registrada en el historial.";
    }

    public List<HistorialNota> historialDe(int idNota) {
        return auditoria.historialPorNota(idNota);
    }
}
