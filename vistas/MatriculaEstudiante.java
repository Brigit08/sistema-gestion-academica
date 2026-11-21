
import java.util.Scanner;

public class MatriculaEstudiante {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== MATRICULA DE ESTUDIANTE ==========");
        System.out.println("1. Registrar matricula");
        System.out.println("2. Consultar matriculas");
        System.out.println("3. Consultar detalles");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("Codigo del estudiante: ");
                String codigo = scanner.nextLine();
                System.out.print("ID de seccion: ");
                String seccion = scanner.nextLine();

                System.out.println("Datos de matricula ingresados: "
                        + codigo + " - " + seccion);
                break;
            case "2":
                System.out.println("Consulta de matriculas.");
                break;
            case "3":
                System.out.println("Consulta de detalles de matricula.");
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
