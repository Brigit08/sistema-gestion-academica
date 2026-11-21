
import java.util.Scanner;

public class Inicio {

    private Scanner scanner;

    public Inicio() {
        scanner = new Scanner(System.in);
    }

    public int mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("     SISTEMA DE GESTION ACADEMICA");
        System.out.println("======================================");
        System.out.println("1. Catalogo de cursos");
        System.out.println("2. Registro de estudiantes");
        System.out.println("3. Gestion de secciones");
        System.out.println("4. Matricula de estudiantes");
        System.out.println("5. Consulta de horarios");
        System.out.println("6. Registro de notas");
        System.out.println("7. Historial de notas");
        System.out.println("8. Registro de asistencia");
        System.out.println("9. Constancias");
        System.out.println("10. Reglas academicas");
        System.out.println("11. Reportes");
        System.out.println("0. Salir");
        System.out.println("======================================");

        System.out.print("Seleccione una opcion: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
