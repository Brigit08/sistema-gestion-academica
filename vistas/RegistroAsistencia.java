
import java.util.Scanner;

public class RegistroAsistencia {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== REGISTRO DE ASISTENCIA ==========");
        System.out.println("1. Registrar asistencia");
        System.out.println("2. Buscar por estudiante");
        System.out.println("3. Buscar por seccion");
        System.out.println("4. Modificar estado");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("Codigo del estudiante: ");
                String codigo = scanner.nextLine();
                System.out.print("ID de seccion: ");
                String seccion = scanner.nextLine();
                System.out.print("Estado de asistencia: ");
                String estado = scanner.nextLine();
                System.out.print("Observacion: ");
                String observacion = scanner.nextLine();

                System.out.println("Datos ingresados: " + codigo
                        + " - " + seccion + " - " + estado
                        + " - " + observacion);
                break;
            case "2":
                System.out.print("Codigo del estudiante: ");
                System.out.println(scanner.nextLine());
                break;
            case "3":
                System.out.print("ID de seccion: ");
                System.out.println(scanner.nextLine());
                break;
            case "4":
                System.out.print("ID de asistencia: ");
                String id = scanner.nextLine();
                System.out.print("Nuevo estado: ");
                String nuevoEstado = scanner.nextLine();

                System.out.println("Datos ingresados: "
                        + id + " - " + nuevoEstado);
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
