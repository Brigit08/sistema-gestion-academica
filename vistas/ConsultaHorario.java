
import java.util.Scanner;

public class ConsultaHorario {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== CONSULTA DE HORARIOS ==========");
        System.out.println("1. Consultar por seccion");
        System.out.println("2. Consultar por aula");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("Ingrese ID de seccion: ");
                String seccion = scanner.nextLine();
                System.out.println("Consulta de horario de seccion: " + seccion);
                break;
            case "2":
                System.out.print("Ingrese ID de aula: ");
                String aula = scanner.nextLine();
                System.out.println("Consulta de horario de aula: " + aula);
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
