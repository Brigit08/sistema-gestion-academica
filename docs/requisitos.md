# Requisitos del sistema

## Funcionales

- Registrar estudiantes y mantener su estado (activo/inactivo).
- Registrar cursos, secciones y horarios.
- Matricular estudiantes en una sección, validando:
  - que no exista un duplicado en la misma sección y periodo;
  - que se cumplan los prerrequisitos del curso;
  - que no haya cruce de horario con otras secciones inscritas.
- Controlar los cupos de cada sección: ninguna matrícula puede superar `cupoMaximo`.
- Registrar notas de evaluación con peso y modificarlas dejando constancia.
- Registrar asistencia por estudiante, fecha y estado (PRESENTE, FALTA, TARDANZA, JUSTIFICADO).
- Emitir constancias con código de verificación.
- Generar reportes de notas, asistencia y ocupación de secciones.
- Definir reglas académicas por facultad y consultar su valor vigente.
- Consultar el historial completo de cambios de cada nota.

## No funcionales

- Durante el periodo de inscripción, el sistema debe atender matrículas simultáneas sin sobrepasar cupos.
- Toda modificación de nota debe registrar quién la hizo, cuándo, valor anterior, valor nuevo y motivo.
- Las reglas académicas se configuran por facultad; si no hay una regla definida se aplica un valor por defecto.
- La interfaz debe ser de escritorio (Java Swing) y el modelo debe estar separado de la vista.
