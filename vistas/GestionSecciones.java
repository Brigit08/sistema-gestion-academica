
import java.util.Scanner;

public class GestionSecciones {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== GESTION DE SECCIONES ==========");
        System.out.println("1. Registrar seccion");
        System.out.println("2. Listar secciones");
        System.out.println("3. Buscar seccion");
        System.out.println("4. Liberar cupo");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("ID de seccion: ");
                String id = scanner.nextLine();
                System.out.print("ID de curso: ");
                String curso = scanner.nextLine();
                System.out.print("ID de periodo: ");
                String periodo = scanner.nextLine();
                System.out.print("ID de docente: ");
                String docente = scanner.nextLine();
                System.out.print("Codigo de seccion: ");
                String codigo = scanner.nextLine();
                System.out.print("Cupo maximo: ");
                String maximo = scanner.nextLine();

                System.out.println("Datos de seccion ingresados.");
                break;
            case "2":
                System.out.println("Listado de secciones.");
                break;
            case "3":
                System.out.print("ID de seccion: ");
                System.out.println(scanner.nextLine());
                break;
            case "4":
                System.out.print("ID de seccion: ");
                System.out.println(scanner.nextLine());
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
