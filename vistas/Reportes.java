
import java.util.Scanner;

public class Reportes {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== REPORTES ==========");
        System.out.println("1. Reporte de matriculas");
        System.out.println("2. Reporte de asistencias");
        System.out.println("3. Reporte de notas");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.println("Generacion de reporte de matriculas.");
                break;
            case "2":
                System.out.println("Generacion de reporte de asistencias.");
                break;
            case "3":
                System.out.println("Generacion de reporte de notas.");
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
