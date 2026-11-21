
import java.util.Scanner;

public class RegistroNotas {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== REGISTRO DE NOTAS ==========");
        System.out.println("1. Registrar nota");
        System.out.println("2. Modificar nota");
        System.out.println("3. Listar notas");
        System.out.println("4. Consultar notas por matricula");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("ID de detalle: ");
                String detalle = scanner.nextLine();
                System.out.print("Tipo de evaluacion: ");
                String tipo = scanner.nextLine();
                System.out.print("Valor: ");
                String valor = scanner.nextLine();
                System.out.print("Peso: ");
                String peso = scanner.nextLine();

                System.out.println("Datos de nota ingresados: "
                        + detalle + " - " + tipo + " - "
                        + valor + " - " + peso);
                break;
            case "2":
                System.out.print("ID de nota: ");
                String id = scanner.nextLine();
                System.out.print("Nuevo valor: ");
                String nuevoValor = scanner.nextLine();
                System.out.print("Motivo: ");
                String motivo = scanner.nextLine();

                System.out.println("Datos de modificacion ingresados.");
                break;
            case "3":
                System.out.println("Listado de notas.");
                break;
            case "4":
                System.out.print("ID de detalle: ");
                System.out.println(scanner.nextLine());
                break;
            case "0":
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }
}
