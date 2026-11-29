package servicio;

import modelo.Curso;
import modelo.DetalleMatricula;
import modelo.Matricula;
import modelo.Nota;
import modelo.RegistroAsistencia;
import modelo.Seccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Arma los reportes académicos a partir de la información del sistema.
 * Cada método devuelve filas listas para mostrar en una tabla o exportar.
 */
public class GeneradorReportes {

    public List<String> notasPorEstudiante(String codigoEstudiante,
                                           List<Matricula> matriculas,
                                           List<DetalleMatricula> detalles,
                                           List<Seccion> secciones,
                                           List<Curso> cursos,
                                           List<Nota> notas) {
        List<String> filas = new ArrayList<>();

        for (Matricula matricula : matriculas) {
            if (!matricula.getCodigoEstudiante().equals(codigoEstudiante)) {
                continue;
            }
            for (DetalleMatricula detalle : detalles) {
                if (detalle.getIdMatricula() != matricula.getIdMatricula()
                        || !"ACTIVO".equalsIgnoreCase(detalle.getEstado())) {
                    continue;
                }

                Seccion seccion = buscarSeccion(secciones, detalle.getIdSeccion());
                Curso curso = seccion == null ? null : buscarCurso(cursos, seccion.getIdCurso());
                String nombreCurso = curso == null ? "Curso desconocido" : curso.getNombre();
                String codigoSeccion = seccion == null ? "-" : seccion.getCodigoSeccion();

                double suma = 0;
                double pesos = 0;
                for (Nota nota : notas) {
                    if (nota.getIdDetalle() == detalle.getIdDetalle()) {
                        suma += nota.getValor() * nota.getPeso();
                        pesos += nota.getPeso();
                    }
                }
                double promedio = pesos == 0 ? 0 : suma / pesos;

                filas.add(String.join("|", nombreCurso, codigoSeccion,
                        String.format(Locale.ROOT, "%.2f", promedio)));
            }
        }
        return filas;
    }

    public List<String> asistenciaPorEstudiante(String codigoEstudiante,
                                                List<RegistroAsistencia> asistencias) {
        List<String> filas = new ArrayList<>();
        for (RegistroAsistencia registro : asistencias) {
            if (registro.getEstudiante() == null
                    || !codigoEstudiante.equals(registro.getEstudiante().getCodigo())) {
                continue;
            }
            filas.add(String.join("|", registro.getFecha(), registro.getEstado()));
        }
        return filas;
    }

    public List<String> ocupacionSecciones(List<Seccion> secciones,
                                           List<DetalleMatricula> detalles) {
        List<String> filas = new ArrayList<>();
        for (Seccion seccion : secciones) {
            int ocupados = 0;
            for (DetalleMatricula detalle : detalles) {
                if (detalle.getIdSeccion() == seccion.getIdSeccion()
                        && "ACTIVO".equalsIgnoreCase(detalle.getEstado())) {
                    ocupados++;
                }
            }
            filas.add(String.join("|",
                    seccion.getCodigoSeccion(),
                    String.valueOf(seccion.getCupoMaximo()),
                    String.valueOf(ocupados),
                    String.valueOf(seccion.getCupoMaximo() - ocupados)));
        }
        return filas;
    }

    public String aCsv(List<String> filas) {
        return String.join(System.lineSeparator(), filas);
    }

    private Seccion buscarSeccion(List<Seccion> secciones, int id) {
        for (Seccion seccion : secciones) {
            if (seccion.getIdSeccion() == id) {
                return seccion;
            }
        }
        return null;
    }

    private Curso buscarCurso(List<Curso> cursos, int id) {
        for (Curso curso : cursos) {
            if (curso.getIdCurso() == id) {
                return curso;
            }
        }
        return null;
    }
}
