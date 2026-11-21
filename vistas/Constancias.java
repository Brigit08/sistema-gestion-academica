
import java.util.Scanner;

public class Constancias {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== CONSTANCIAS ==========");
        System.out.println("1. Emitir constancia");
        System.out.println("2. Consultar constancias");
        System.out.println("3. Buscar por estudiante");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("Codigo del estudiante: ");
                String codigo = scanner.nextLine();
                System.out.print("Tipo de constancia: ");
                String tipo = scanner.nextLine();
                System.out.print("Descripcion: ");
                String descripcion = scanner.nextLine();

                System.out.println("Datos ingresados: " + codigo
                        + " - " + tipo + " - " + descripcion);
                break;
            case "2":
                System.out.println("Consulta de constancias.");
                break;
            case "3":
                System.out.print("Codigo del estudiante: ");
                System.out.println(scanner.nextLine());
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
