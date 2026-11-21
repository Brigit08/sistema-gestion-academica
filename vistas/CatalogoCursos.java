
import java.util.Scanner;

public class CatalogoCursos {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== CATALOGO DE CURSOS ==========");
        System.out.println("1. Listar cursos");
        System.out.println("2. Buscar curso");
        System.out.println("3. Registrar curso");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.println("Listado de cursos");
                break;
            case "2":
                System.out.print("Ingrese codigo del curso: ");
                System.out.println("Codigo: " + scanner.nextLine());
                break;
            case "3":
                System.out.print("Codigo: ");
                String codigo = scanner.nextLine();
                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Creditos: ");
                String creditos = scanner.nextLine();
                System.out.print("Ciclo: ");
                String ciclo = scanner.nextLine();

                System.out.println("Datos ingresados: " + codigo + " - "
                        + nombre + " - " + creditos + " - " + ciclo);
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
