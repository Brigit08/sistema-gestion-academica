
import java.util.Scanner;

public class ReglasAcademicas {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== REGLAS ACADEMICAS ==========");
        System.out.println("1. Registrar regla");
        System.out.println("2. Listar reglas");
        System.out.println("3. Cambiar estado");
        System.out.println("4. Modificar valor");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("ID de regla: ");
                String id = scanner.nextLine();
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Descripcion: ");
                String descripcion = scanner.nextLine();
                System.out.print("Valor: ");
                String valor = scanner.nextLine();

                System.out.println("Datos de regla ingresados.");
                break;
            case "2":
                System.out.println("Listado de reglas academicas.");
                break;
            case "3":
                System.out.print("ID de regla: ");
                String idRegla = scanner.nextLine();
                System.out.print("Activar regla (true/false): ");
                String activa = scanner.nextLine();

                System.out.println("Datos ingresados: "
                        + idRegla + " - " + activa);
                break;
            case "4":
                System.out.print("ID de regla: ");
                String idModificar = scanner.nextLine();
                System.out.print("Nuevo valor: ");
                String nuevoValor = scanner.nextLine();

                System.out.println("Datos ingresados: "
                        + idModificar + " - " + nuevoValor);
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
