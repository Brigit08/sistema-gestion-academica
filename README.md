# Sistema de Gestión Académica Universitaria

Proyecto del curso de Ingeniería de Software (docente: Omar Sulca), Grupo 6 — Universidad de Huánuco (UDH), P.A.P. Ingeniería de Sistemas e Informática, 2026-II.

## Descripción

Aplicación de escritorio en Java (Swing) para gestionar la matrícula universitaria: valida prerrequisitos y cruces de horario, controla los cupos por sección, registra notas y asistencia, emite constancias y reportes, aplica reglas académicas configurables por facultad y conserva un historial auditable de cada cambio de nota.

## Estructura

El código sigue una arquitectura por capas, con paquetes y carpetas equivalentes:

```
src/main/java/
├── principal/     punto de entrada de la aplicación
├── modelo/        entidades del dominio (Estudiante, Curso, Seccion, Matricula, Nota, ...)
├── vista/         ventanas Swing (Inicio, RegistroEstudiantes, MatriculaEstudiante, ...)
├── controlador/   coordinan las vistas con los servicios y comparten el estado
├── servicio/      reglas de negocio (cupos, prerrequisitos, horarios, auditoría, reportes)
└── util/          inicialización y configuración de la base de datos
src/test/java/pruebas/   pruebas funcionales del sistema
docs/                    requisitos, modelo de clases, reglas, diagramas e informes
lib/                     dependencias (MySQL Connector/J)
```

`SistemaAcademico` es el punto único de acceso a los controladores: todas las ventanas comparten la misma información en memoria.

## Compilación y ejecución

Requiere JDK 17 o superior (se probó con JDK 21).

```bat
compilar.bat
ejecutar.bat
```

También se puede compilar manualmente desde una terminal:

```bat
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -cp "lib\*" -d out @sources.txt
del sources.txt
java -cp "out;lib\*" principal.Main
```

### Prueba automática

Con el proyecto ya compilado, ejecuta las 47 verificaciones de login, estudiantes, cursos, secciones, matrícula, cupos, prerrequisitos, horarios, notas, auditoría, reglas, asistencia, constancias y reportes:

```bat
java -cp "out;lib\*" pruebas.PruebaSistema
```

Si MySQL no está activo, la interfaz gráfica abre igual y solo muestra un aviso en consola; la prueba automática no necesita base de datos.

## Base de datos

Al iniciar, el sistema crea la base de datos `gestion_academica_udh` y sus tablas en MySQL/MariaDB. Los datos de conexión se pueden cambiar sin editar el código:

```bat
java -Ddb.host=jdbc:mysql://localhost:3306/ -Ddb.name=gestion_academica_udh -Ddb.user=root -Ddb.password=clave -cp "out;lib\*" principal.Main
```

Usuario de demostración: `admin` / `admin123`.

## Cobertura de requisitos

| Requisito | Implementación |
|---|---|
| Matrícula con prerrequisitos y cruce de horario | `MatriculaControlador`, `ValidadorPrerrequisitos`, `ValidadorCruceHorario` |
| Cupos por sección sin sobrepasarlos | `ControlCupos` (operación atómica y sincronizada) y restricción `CHECK` en la tabla `secciones` |
| Registro de notas y asistencia | `RegistroNotas`, `NotaControlador`, `VentanaRegistroAsistencia`, `AsistenciaControlador` |
| Constancias y reportes | `GeneradorConstancias`, `GeneradorReportes` y sus ventanas |
| Reglas configurables por facultad | `MotorReglasAcademicas`, `ReglaAcademicaControlador` |
| Historial auditable de notas | `AuditoriaNotas` e `HistorialNota`; todo cambio guarda usuario, motivo, valor anterior y fecha |

Para el escenario de miles de matrículas simultáneas, la reserva de cupo es una única operación sincronizada (`reservarCupo`): verificar y aumentar el contador ocurre sin interrupciones, y la base de datos impide superar `capacidad_maxima`.

## Integrantes

| Integrante | Rama |
|---|---|
| Brigit Gallardo Torres (representante) | `brigit` |
| Vanessa Fernández Ponce | `vanessa` |
| Angelo Quispe Morales | `angelo` |
| Josep Lopez Castillo | `josep` |
| Benji Del Águila Villanueva | `benji` |
