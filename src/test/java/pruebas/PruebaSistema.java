package pruebas;

import controlador.SistemaAcademico;
import modelo.Estudiante;
import modelo.HistorialNota;
import modelo.Horario;
import modelo.Prerrequisito;
import modelo.RegistroAsistencia;
import servicio.MotorReglasAcademicas;

import java.sql.Time;
import java.util.List;

public class PruebaSistema {

    private static int aprobadas;
    private static int fallidas;

    public static void main(String[] args) {
        SistemaAcademico sistema = new SistemaAcademico();

        probarLogin(sistema);
        probarEstudiantes(sistema);
        probarCursos(sistema);
        probarSecciones(sistema);
        probarMatriculas(sistema);
        probarNotas(sistema);
        probarReglas(sistema);
        probarAsistencia(sistema);
        probarConstanciasYReportes(sistema);

        System.out.println();
        System.out.println("Resultado: " + aprobadas + " correctas, " + fallidas + " incorrectas");
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    private static void probarLogin(SistemaAcademico sistema) {
        verificar("Ingreso admin/admin123",
                sistema.getLogin().iniciarSesion("admin", "admin123") != null);
        verificar("Rechazo de clave incorrecta",
                sistema.getLogin().iniciarSesion("admin", "clave-mala") == null);
        verificar("Sesión activa", sistema.getLogin().getUsuarioActual() != null);
    }

    private static void probarEstudiantes(SistemaAcademico sistema) {
        verificar("Registro de estudiante 2026001",
                sistema.getEstudiante().registrarEstudiante(
                        "2026001", "Ana", "Torres", "74125896",
                        "ana@udh.edu.pe", 1, "ACTIVO"));
        verificar("Registro de estudiante 2026002",
                sistema.getEstudiante().registrarEstudiante(
                        "2026002", "Luis", "Mendoza", "78945612",
                        "luis@udh.edu.pe", 1, "ACTIVO"));
        verificar("Rechazo de DNI inválido",
                !sistema.getEstudiante().registrarEstudiante(
                        "2026003", "Mala", "Dni", "123",
                        "x@udh.edu.pe", 1, "ACTIVO"));
        verificar("Rechazo de código duplicado",
                !sistema.getEstudiante().registrarEstudiante(
                        "2026001", "Ana", "Torres", "74125896",
                        "ana2@udh.edu.pe", 1, "ACTIVO"));
        verificar("Búsqueda por código",
                sistema.getEstudiante().buscarEstudiante("2026001") != null);
    }

    private static void probarCursos(SistemaAcademico sistema) {
        verificar("Registro de MAT101",
                sistema.getCurso().registrarCurso(
                        1, "MAT101", "Matemática", 4, 1, 1).contains("correctamente"));
        verificar("Registro de MAT201",
                sistema.getCurso().registrarCurso(
                        2, "MAT201", "Matemática II", 3, 2, 1).contains("correctamente"));

        sistema.getPrerrequisitos().add(new Prerrequisito(2, 1));
        verificar("Prerrequisito MAT201 -> MAT101",
                sistema.getPrerrequisitos().size() == 1);
    }

    private static void probarSecciones(SistemaAcademico sistema) {
        verificar("Sección 1",
                sistema.getSeccion().registrarSeccion(1, 1, 1, 1, "A", 1).contains("correctamente"));
        verificar("Sección 2",
                sistema.getSeccion().registrarSeccion(2, 2, 1, 1, "A", 2).contains("correctamente"));
        verificar("Sección 3",
                sistema.getSeccion().registrarSeccion(3, 2, 1, 1, "B", 2).contains("correctamente"));
        verificar("Sección 4",
                sistema.getSeccion().registrarSeccion(4, 2, 1, 1, "C", 2).contains("correctamente"));
        verificar("Rechazo de sección duplicada",
                sistema.getSeccion().registrarSeccion(1, 1, 1, 1, "A", 1).contains("ya existe"));

        sistema.getHorarios().add(new Horario(1, 1, 1, "Lunes",
                Time.valueOf("08:00:00"), Time.valueOf("10:00:00")));
        sistema.getHorarios().add(new Horario(2, 2, 1, "Martes",
                Time.valueOf("08:00:00"), Time.valueOf("10:00:00")));
        sistema.getHorarios().add(new Horario(3, 3, 1, "Miércoles",
                Time.valueOf("08:00:00"), Time.valueOf("10:00:00")));
        sistema.getHorarios().add(new Horario(4, 4, 1, "Lunes",
                Time.valueOf("09:00:00"), Time.valueOf("11:00:00")));
        verificar("Horarios registrados", sistema.getHorarios().size() == 4);
    }

    private static void probarMatriculas(SistemaAcademico sistema) {
        verificar("Matrícula en sección 1",
                sistema.getMatricula().matricular("2026001", 1).contains("correctamente"));
        verificar("Cupo agotado bloquea segunda matrícula",
                sistema.getMatricula().matricular("2026002", 1).contains("cupos"));
        verificar("Prerrequisito bloquea MAT201 sin nota aprobada",
                sistema.getMatricula().matricular("2026001", 2).contains("prerrequisitos"));
        verificar("Rechazo de matrícula duplicada",
                sistema.getMatricula().matricular("2026001", 1).contains("ya está inscrito"));
    }

    private static void probarNotas(SistemaAcademico sistema) {
        verificar("Registro de nota 12",
                sistema.getNota().registrarNota(1, 1, "EXAMEN", 12, 1).contains("correctamente"));
        verificar("Cruce de horario bloquea sección 4",
                sistema.getMatricula().matricular("2026001", 4).contains("cruce de horario"));
        verificar("Matrícula en sección 3 sin cruce",
                sistema.getMatricula().matricular("2026001", 3).contains("correctamente"));
        verificar("Modificación de nota",
                sistema.getNota().modificarNota(1, 15, 1, "Reclamo revisado").contains("historial"));

        List<HistorialNota> historial = sistema.getNota().historialDe(1);
        verificar("Auditoría guardó el cambio",
                historial.size() == 1
                && historial.get(0).getValorAnterior() == 12.0
                && historial.get(0).getValorNuevo() == 15.0);
        verificar("Rechazo de nota sin motivo",
                sistema.getNota().modificarNota(1, 16, 1, "").contains("motivo"));
        verificar("Rechazo de nota fuera de rango",
                sistema.getNota().registrarNota(2, 1, "EXAMEN", 25, 1).contains("entre 0 y 20"));
        verificar("Nota permaneció en 15",
                sistema.getNota().buscarNota(1).getValor() == 15.0);
    }

    private static void probarReglas(SistemaAcademico sistema) {
        verificar("Créditos regulares",
                sistema.getMotorReglas().maximoCreditos(1, 10) == 22);
        verificar("Créditos por alto rendimiento",
                sistema.getMotorReglas().maximoCreditos(1, 15) == 26);
        verificar("Nota mínima aprobatoria",
                sistema.getMotorReglas().notaMinimaAprobatoria(1) == 11.0);
        verificar("Asistencia mínima",
                sistema.getMotorReglas().asistenciaMinima(1) == 75.0);

        sistema.getReglaAcademica().modificarRegla(1, 30);
        verificar("Regla modificada se aplica",
                sistema.getMotorReglas().maximoCreditos(1, 10) == 30);
        sistema.getReglaAcademica().modificarRegla(1, 22);
        verificar("Regla restaurada",
                sistema.getMotorReglas().maximoCreditos(1, 10) == 22);
    }

    private static void probarAsistencia(SistemaAcademico sistema) {
        Estudiante ana = sistema.getEstudiante().buscarEstudiante("2026001");
        Estudiante luis = sistema.getEstudiante().buscarEstudiante("2026002");

        verificar("Registro de asistencia",
                sistema.getAsistencia().registrarAsistencia(
                        new RegistroAsistencia(1, ana, "2026-11-29", "PRESENTE")));
        verificar("Rechazo de asistencia duplicada",
                !sistema.getAsistencia().registrarAsistencia(
                        new RegistroAsistencia(1, ana, "2026-11-29", "PRESENTE")));
        verificar("Registro de asistencia 2",
                sistema.getAsistencia().registrarAsistencia(
                        new RegistroAsistencia(2, luis, "2026-11-29", "TARDANZA")));
        verificar("Búsqueda por fecha",
                sistema.getAsistencia().buscarPorFecha("2026-11-29").size() == 2);
        verificar("Actualización de estado",
                sistema.getAsistencia().actualizarEstado(2, "PRESENTE")
                && "PRESENTE".equals(sistema.getAsistencia().buscarPorId(2).getEstado()));
        verificar("Eliminación de asistencia",
                sistema.getAsistencia().eliminarAsistencia(2));
    }

    private static void probarConstanciasYReportes(SistemaAcademico sistema) {
        verificar("Constancia generada",
                sistema.getConstancia().registrarConstancia("2026001", "Matrícula").contains("UDH-"));
        String codigo = sistema.getConstancia().listarConstancias().get(0).getCodigoVerificacion();
        verificar("Código de constancia válido",
                sistema.getConstancia().verificarCodigo(codigo));

        List<String> notas = sistema.getGeneradorReportes().notasPorEstudiante(
                "2026001", sistema.getMatriculas(), sistema.getDetalles(),
                sistema.getSecciones(), sistema.getCursos(), sistema.getNotas());
        verificar("Reporte de notas",
                notas.size() == 2
                && notas.get(0).contains("Matemática")
                && notas.get(0).contains("15.00"));

        List<String> asistencias = sistema.getGeneradorReportes().asistenciaPorEstudiante(
                "2026001", sistema.getAsistencias());
        verificar("Reporte de asistencia",
                asistencias.size() == 1 && asistencias.get(0).contains("PRESENTE"));

        List<String> ocupacion = sistema.getGeneradorReportes().ocupacionSecciones(
                sistema.getSecciones(), sistema.getDetalles());
        verificar("Reporte de ocupación",
                ocupacion.size() == 4 && ocupacion.get(0).endsWith("|0"));
        verificar("Exportación CSV",
                sistema.getGeneradorReportes().aCsv(ocupacion).contains(System.lineSeparator()));
    }

    private static void verificar(String nombre, boolean condicion) {
        if (condicion) {
            aprobadas++;
            System.out.println("OK    " + nombre);
        } else {
            fallidas++;
            System.out.println("FALLO " + nombre);
        }
    }
}
