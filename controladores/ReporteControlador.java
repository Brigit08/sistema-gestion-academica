

import java.util.List;

public class ReporteControlador {

    private GeneradorReportes generador;

    public ReporteControlador() {
        this.generador = new GeneradorReportes();
    }

    public String generarReporteMatriculas(List<Matricula> matriculas) {
        return generador.reporteMatriculas(matriculas);
    }

    public String generarReporteAsistencias(List<Asistencia> asistencias) {
        return generador.reporteAsistencias(asistencias);
    }

    public String generarReporteNotas(List<Nota> notas) {
        return generador.reporteNotas(notas);
    }
}
