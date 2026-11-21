
import java.util.ArrayList;
import java.util.List;

public class NotaControlador {

    private List<Nota> notas;
    private List<HistorialNota> historial;
    private AuditoriaNotas auditoria;

    public NotaControlador(
            List<Nota> notas,
            List<HistorialNota> historial) {

        this.notas = notas;
        this.historial = historial;
        this.auditoria = new AuditoriaNotas();
    }

    public String registrarNota(
            int idNota,
            int idDetalle,
            String tipoEvaluacion,
            double valor,
            double peso) {

        if (valor < 0 || peso <= 0) {
            return "El valor o peso de la nota no es válido.";
        }

        if (tipoEvaluacion == null || tipoEvaluacion.trim().isEmpty()) {
            return "Debe ingresar el tipo de evaluación.";
        }

        for (Nota nota : notas) {
            if (nota.getIdNota() == idNota) {
                return "El código de nota ya existe.";
            }
        }

        Nota nuevaNota = new Nota(
            idNota,
            idDetalle,
            tipoEvaluacion,
            valor,
            peso
        );

        notas.add(nuevaNota);

        return "Nota registrada correctamente.";
    }

    public String modificarNota(
            int idNota,
            double nuevoValor,
            int idUsuario,
            String motivo) {

        if (nuevoValor < 0) {
            return "La nota no puede ser negativa.";
        }

        if (motivo == null || motivo.trim().isEmpty()) {
            return "Debe indicar el motivo de la modificación.";
        }

        for (Nota nota : notas) {

            if (nota.getIdNota() == idNota) {

                double valorAnterior = nota.getValor();

                nota.setValor(nuevoValor);

                auditoria.registrarCambio(
                    nota,
                    valorAnterior,
                    idUsuario,
                    motivo,
                    historial
                );

                return "Nota modificada correctamente.";
            }
        }

        return "No se encontró la nota.";
    }

    public List<Nota> listarNotas() {
        return notas;
    }

    public List<Nota> listarNotasPorDetalle(int idDetalle) {

        List<Nota> resultado = new ArrayList<>();

        for (Nota nota : notas) {

            if (nota.getIdDetalle() == idDetalle) {
                resultado.add(nota);
            }
        }

        return resultado;
    }

    public List<HistorialNota> listarHistorial() {
        return historial;
    }

    public List<HistorialNota> listarHistorialPorNota(int idNota) {

        List<HistorialNota> resultado = new ArrayList<>();

        for (HistorialNota registro : historial) {

            if (registro.getIdNota() == idNota) {
                resultado.add(registro);
            }
        }

        return resultado;
    }
}
