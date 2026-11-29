# Reglas académicas (configurables por facultad)

`MotorReglasAcademicas` lee las reglas de `ReglaAcademica` filtrando por `idFacultad` y `tipo`. Cuando la facultad no define una regla, se usa el valor por defecto indicado abajo.

| Clave (`tipo`) | Valor por defecto | Uso |
|---|---|---|
| `MAX_CREDITOS_REGULAR` | 22 | Límite de créditos por matrícula |
| `MAX_CREDITOS_ALTO_RENDIMIENTO` | 26 | Límite ampliado según promedio |
| `PROMEDIO_MINIMO_BONO` | 14.00 | Promedio a partir del cual aplica el límite ampliado |
| `NOTA_MINIMA_APROBATORIA` | 11.00 | Nota mínima para aprobar |
| `ASISTENCIA_MINIMA` | 75.00 | Porcentaje mínimo de asistencia |

La escala de notas va de 0 a 20. Los tipos de evaluación y sus pesos se registran junto con cada nota; el promedio ponderado se calcula como `suma(nota * peso) / suma(peso)`.

Ningún cambio de nota se aplica sin registrar su motivo en `AuditoriaNotas`.
