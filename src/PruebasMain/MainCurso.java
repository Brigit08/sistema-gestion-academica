package PruebasMain;
import clases.Curso;
import clases.Prerrequisito;
import controladores.CursoControlador;
import java.util.Arrays;
import java.util.List;

public class MainCurso {

    public static void main(String[] args) {
        CursoControlador controlador = new CursoControlador();

        System.out.println("1. Registrar Curso ");
        Curso c1 = new Curso(1, "SIS-101", "Introduccion a la Programacion", 4, 1, 10);
        Curso c2 = new Curso(2, "SIS-201", "Programacion Orientada a Objetos", 4, 2, 10);
        Curso c3 = new Curso(3, "SIS-301", "Estructura de Datos", 4, 3, 10);
        Curso duplicado = new Curso(4, "SIS-101", "Curso Duplicado", 3, 1, 10);

        System.out.println("Registrar SIS-101: " + controlador.registrarCurso(c1));
        System.out.println("Registrar SIS-201: " + controlador.registrarCurso(c2));
        System.out.println("Registrar SIS-301: " + controlador.registrarCurso(c3));
        System.out.println("Registrar duplicado SIS-101: " + controlador.registrarCurso(duplicado));

        System.out.println("\n 2. Listar curso");
        for (Curso c : controlador.listarCursos()) {
            System.out.println(c.getIdCurso() + " | " + c.getCodigo() + " | " + c.getNombre()
                    + " | Cred: " + c.getCreditos() + " | Ciclo: " + c.getCiclo()
                    + " | Carrera: " + c.getIdCarrera());
        }

        System.out.println("\n 3. Buscar y actualizar");
        Curso buscado = controlador.buscarPorCodigo("SIS-201");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.getNombre());
            Curso actualizado = new Curso(2, "SIS-201", "POO Avanzada", 5, 2, 10);
            System.out.println("Actualizar SIS-201: " + controlador.actualizarCurso(actualizado));
            System.out.println("Nuevo nombre: " + controlador.buscarPorId(2).getNombre());
        }

        System.out.println("\n 4. Prerrequisitos");

        System.out.println("Agregar req 1 a curso 2: " + controlador.agregarPrerrequisito(2, 1));

        System.out.println("Agregar req 1 a curso 3: " + controlador.agregarPrerrequisito(3, 1));
        System.out.println("Agregar req 2 a curso 3: " + controlador.agregarPrerrequisito(3, 2));

        System.out.println("Agregar duplicado (2 -> 1): " + controlador.agregarPrerrequisito(2, 1));
        System.out.println("Agregar auto-requisito (2 -> 2): " + controlador.agregarPrerrequisito(2, 2));

        System.out.println("\nPrerrequisitos del curso 3 (SIS-301):");
        for (Prerrequisito p : controlador.listarPrerrequisitos(3)) {
            Curso reqCurso = controlador.buscarPorId(p.getIdCursoRequisito());
            String nombreReq = (reqCurso != null) ? reqCurso.getNombre() : "Desconocido";
            System.out.println(" - Curso " + p.getIdCurso() + " requiere ID " + p.getIdCursoRequisito() + " (" + nombreReq + ")");
        }

        System.out.println("\n 5. Validar si cumple los prerrequisitos ");
        List<Integer> aprobadosParcial = Arrays.asList(1);
        List<Integer> aprobadosCompletos = Arrays.asList(1, 2);

        System.out.println("Curso 3 con solo [1]: " + controlador.cumplePrerrequisitos(3, aprobadosParcial));
        System.out.println("Curso 3 con [1, 2]: " + controlador.cumplePrerrequisitos(3, aprobadosCompletos));

        System.out.println("\n 6.Quitar prerrequisitos y eliminar curso");
        System.out.println("Quitar req 1 de curso 2: " + controlador.quitarPrerrequisito(2, 1));
        System.out.println("Eliminar curso SIS-101: " + controlador.eliminarCurso("SIS-101"));
        System.out.println("Total cursos restantes: " + controlador.listarCursos().size());
    }
}