import java.util.Date;
import java.util.List;

public class AuditoriaNotas {

    public void registrarCambio(
            Nota nota,
            double valorAnterior,
            int idUsuario,
            String motivo,
            List<HistorialNota> historial) {

        int nuevoId = historial.size() + 1;

        HistorialNota registro = new HistorialNota(
            nuevoId,
            nota.getIdNota(),
            valorAnterior,
            nota.getValor(),
            idUsuario,
            new Date(),
            motivo
        );

        historial.add(registro);
    }
}
