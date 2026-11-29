package controlador;

import modelo.Constancia;
import modelo.Curso;
import modelo.DetalleMatricula;
import modelo.Estudiante;
import modelo.Horario;
import modelo.Matricula;
import modelo.Nota;
import modelo.Prerrequisito;
import modelo.RegistroAsistencia;
import modelo.ReglaAcademica;
import modelo.Seccion;
import modelo.Usuario;
import servicio.AuditoriaNotas;
import servicio.EstudianteService;
import servicio.GeneradorConstancias;
import servicio.GeneradorReportes;
import servicio.MotorReglasAcademicas;

import java.util.ArrayList;
import java.util.List;

/**
 * Reúne los controladores y comparte el estado entre las ventanas del sistema.
 */
public class SistemaAcademico {

    private final List<Estudiante> estudiantes = new ArrayList<>();
    private final List<Curso> cursos = new ArrayList<>();
    private final List<Seccion> secciones = new ArrayList<>();
    private final List<Horario> horarios = new ArrayList<>();
    private final List<Matricula> matriculas = new ArrayList<>();
    private final List<DetalleMatricula> detalles = new ArrayList<>();
    private final List<Prerrequisito> prerrequisitos = new ArrayList<>();
    private final List<Nota> notas = new ArrayList<>();
    private final List<RegistroAsistencia> asistencias = new ArrayList<>();
    private final List<ReglaAcademica> reglas = new ArrayList<>();
    private final List<Constancia> constancias = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();

    private final AuditoriaNotas auditoria = new AuditoriaNotas();
    private final GeneradorConstancias generadorConstancias = new GeneradorConstancias();
    private final GeneradorReportes generadorReportes = new GeneradorReportes();
    private final MotorReglasAcademicas motorReglas;

    private final EstudianteControlador estudianteControlador;
    private final CursoControlador cursoControlador;
    private final SeccionControlador seccionControlador;
    private final NotaControlador notaControlador;
    private final AsistenciaControlador asistenciaControlador;
    private final MatriculaControlador matriculaControlador;
    private final ReglaAcademicaControlador reglaControlador;
    private final ConstanciaControlador constanciaControlador;
    private final LoginControlador loginControlador;
    private final ReporteControlador reporteControlador;

    public SistemaAcademico() {
        motorReglas = new MotorReglasAcademicas(reglas);

        estudianteControlador = new EstudianteControlador(new EstudianteService(estudiantes));
        cursoControlador = new CursoControlador(cursos);
        seccionControlador = new SeccionControlador(secciones);
        notaControlador = new NotaControlador(notas, auditoria);
        asistenciaControlador = new AsistenciaControlador(asistencias);
        matriculaControlador = new MatriculaControlador(matriculas, detalles, secciones,
                horarios, cursos, prerrequisitos, notas);
        reglaControlador = new ReglaAcademicaControlador(reglas);
        constanciaControlador = new ConstanciaControlador(constancias, generadorConstancias);
        loginControlador = new LoginControlador(usuarios);
        reporteControlador = new ReporteControlador(notaControlador, asistenciaControlador);

        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        loginControlador.agregarUsuario(
                new Usuario(1, "admin", "admin123", "ADMINISTRADOR", true));

        reglas.add(new ReglaAcademica(1, 1, MotorReglasAcademicas.MAX_CREDITOS_REGULAR,
                22.0, "Créditos máximos por matrícula"));
        reglas.add(new ReglaAcademica(2, 1, MotorReglasAcademicas.MAX_CREDITOS_ALTO_RENDIMIENTO,
                26.0, "Créditos máximos para alto rendimiento"));
        reglas.add(new ReglaAcademica(3, 1, MotorReglasAcademicas.PROMEDIO_MINIMO_BONO,
                14.0, "Promedio mínimo para el bono de créditos"));
        reglas.add(new ReglaAcademica(4, 1, MotorReglasAcademicas.NOTA_MINIMA_APROBATORIA,
                11.0, "Nota mínima aprobatoria"));
        reglas.add(new ReglaAcademica(5, 1, MotorReglasAcademicas.ASISTENCIA_MINIMA,
                75.0, "Porcentaje mínimo de asistencia"));
    }

    public EstudianteControlador getEstudiante() {
        return estudianteControlador;
    }

    public CursoControlador getCurso() {
        return cursoControlador;
    }

    public SeccionControlador getSeccion() {
        return seccionControlador;
    }

    public NotaControlador getNota() {
        return notaControlador;
    }

    public AsistenciaControlador getAsistencia() {
        return asistenciaControlador;
    }

    public MatriculaControlador getMatricula() {
        return matriculaControlador;
    }

    public ReglaAcademicaControlador getReglaAcademica() {
        return reglaControlador;
    }

    public ConstanciaControlador getConstancia() {
        return constanciaControlador;
    }

    public LoginControlador getLogin() {
        return loginControlador;
    }

    public ReporteControlador getReporte() {
        return reporteControlador;
    }

    public AuditoriaNotas getAuditoria() {
        return auditoria;
    }

    public GeneradorReportes getGeneradorReportes() {
        return generadorReportes;
    }

    public MotorReglasAcademicas getMotorReglas() {
        return motorReglas;
    }

    public List<Horario> getHorarios() {
        return horarios;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }

    public List<DetalleMatricula> getDetalles() {
        return detalles;
    }

    public List<Nota> getNotas() {
        return notas;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public List<Seccion> getSecciones() {
        return secciones;
    }

    public List<RegistroAsistencia> getAsistencias() {
        return asistencias;
    }

    public List<Prerrequisito> getPrerrequisitos() {
        return prerrequisitos;
    }

    public List<ReglaAcademica> getReglas() {
        return reglas;
    }
}
