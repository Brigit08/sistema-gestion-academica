
import java.util.List;

public class GeneradorReportes {

    public String reporteMatriculas(List<Matricula> matriculas) {

        StringBuilder reporte = new StringBuilder();

        reporte.append("REPORTE DE MATRÍCULAS\n");
        reporte.append("====================\n");

        reporte.append("Total de matrículas: ")
               .append(matriculas.size()).append("\n\n");

        for (Matricula matricula : matriculas) {
            reporte.append("ID: ")
                   .append(matricula.getIdMatricula())
                   .append(" | Estudiante: ")
                   .append(matricula.getCodigoEstudiante())
                   .append(" | Periodo: ")
                   .append(matricula.getIdPeriodo())
                   .append(" | Estado: ")
                   .append(matricula.getEstado())
                   .append(" | Créditos: ")
                   .append(matricula.getTotalCreditos())
                   .append("\n");
        }

        return reporte.toString();
    }

    public String reporteAsistencias(List<Asistencia> asistencias) {

        StringBuilder reporte = new StringBuilder();

        reporte.append("REPORTE DE ASISTENCIAS\n");
        reporte.append("=====================\n");

        reporte.append("Total de registros: ")
               .append(asistencias.size()).append("\n\n");

        for (Asistencia asistencia : asistencias) {
            reporte.append("Estudiante: ")
                   .append(asistencia.getCodigoEstudiante())
                   .append(" | Sección: ")
                   .append(asistencia.getIdSeccion())
                   .append(" | Estado: ")
                   .append(asistencia.getEstado())
                   .append(" | Fecha: ")
                   .append(asistencia.getFecha())
                   .append("\n");
        }

        return reporte.toString();
    }

    public String reporteNotas(List<Nota> notas) {

        StringBuilder reporte = new StringBuilder();

        reporte.append("REPORTE DE NOTAS\n");
        reporte.append("================\n");

        reporte.append("Total de notas: ")
               .append(notas.size()).append("\n\n");

        for (Nota nota : notas) {
            reporte.append("ID: ")
                   .append(nota.getIdNota())
                   .append(" | Detalle: ")
                   .append(nota.getIdDetalle())
                   .append(" | Evaluación: ")
                   .append(nota.getTipoEvaluacion())
                   .append(" | Valor: ")
                   .append(nota.getValor())
                   .append(" | Peso: ")
                   .append(nota.getPeso())
                   .append("\n");
        }

        return reporte.toString();
    }
}
