# Modelo de clases

Diagramas: `diagramas/diagrama-clases.drawio` y `diagramas/diagrama-casos-uso.drawio` (también en PNG).

## Entidades

- **Facultad**: idFacultad, nombre
- **Carrera**: idCarrera, nombre, idFacultad
- **Estudiante**: codigo, nombres, apellidos, dni, correo, idCarrera, estado
- **ReglaAcademica**: idRegla, idFacultad, tipo, valor, descripcion
- **Curso**: idCurso, codigo, nombre, creditos, ciclo, idCarrera
- **Prerrequisito**: idCurso, idCursoRequisito
- **PeriodoAcademico**: idPeriodo, nombre, fechaInicio, fechaFin, inicioMatricula, finMatricula
- **Docente**: idDocente, nombres, apellidos, correo, especialidad
- **Aula**: idAula, nombre, capacidad
- **Seccion**: idSeccion, idCurso, idPeriodo, idDocente, codigoSeccion, cupoMaximo, cupoOcupado
- **Horario**: idHorario, idSeccion, idAula, diaSemana, horaInicio, horaFin
- **Matricula**: idMatricula, codigoEstudiante, idPeriodo, fecha, estado, totalCreditos
- **DetalleMatricula**: idDetalle, idMatricula, idSeccion, estado
- **Nota**: idNota, idDetalle, tipoEvaluacion, valor, peso
- **HistorialNota**: idHistorial, idNota, valorAnterior, valorNuevo, idUsuario, fechaCambio, motivo
- **RegistroAsistencia**: id, estudiante, fecha, estado
- **Constancia**: idConstancia, codigoEstudiante, tipo, fechaEmision, codigoVerificacion
- **Usuario**: idUsuario, username, passwordHash, rol, activo

## Relaciones

- Facultad (1) — Carrera (*): tiene
- Facultad (1) — ReglaAcademica (*): define
- Carrera (1) — Estudiante (*): tiene
- Carrera (1) — Curso (*): incluye
- Curso (1) — Prerrequisito (*): requiere
- Curso (1) — Seccion (*): se dicta en
- PeriodoAcademico (1) — Seccion (*): ofrece
- Docente (1) — Seccion (*): dicta
- Seccion (1) — Horario (*): tiene
- Aula (1) — Horario (*): se usa en
- Estudiante (1) — Matricula (*): realiza
- PeriodoAcademico (1) — Matricula (*): abre
- Matricula (1) — DetalleMatricula (*): contiene
- Seccion (1) — DetalleMatricula (*): recibe
- DetalleMatricula (1) — Nota (*): genera
- Nota (1) — HistorialNota (*): audita
- Usuario (1) — HistorialNota (*): realiza
- Estudiante (1) — Constancia (*): solicita

## Persistencia

`InicializadorDB` crea las tablas `facultades`, `estudiantes`, `cursos`, `prerrequisitos`, `secciones`, `matriculas`, `notas`, `auditoria_notas` y `asistencias` al iniciar la aplicación. La restricción `CHECK (matriculados_actuales <= capacidad_maxima)` evita que la base de datos acepte cupos sobrepasados.
