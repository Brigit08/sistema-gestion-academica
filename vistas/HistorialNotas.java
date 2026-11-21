
import java.util.Scanner;

public class HistorialNotas {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== HISTORIAL DE NOTAS ==========");
        System.out.println("1. Consultar historial completo");
        System.out.println("2. Buscar historial por nota");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.println("Consulta del historial completo.");
                break;
            case "2":
                System.out.print("Ingrese ID de nota: ");
                String idNota = scanner.nextLine();
                System.out.println("Historial de la nota: " + idNota);
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
