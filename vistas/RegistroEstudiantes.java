
import java.util.Scanner;

public class RegistroEstudiantes {

    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        System.out.println("\n========== REGISTRO DE ESTUDIANTES ==========");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("0. Regresar");
        System.out.print("Seleccione una opcion: ");

        String opcion = scanner.nextLine();

        switch (opcion) {
            case "1":
                System.out.print("Codigo: ");
                String codigo = scanner.nextLine();
                System.out.print("Nombres: ");
                String nombres = scanner.nextLine();
                System.out.print("Apellidos: ");
                String apellidos = scanner.nextLine();
                System.out.print("DNI: ");
                String dni = scanner.nextLine();
                System.out.print("Correo: ");
                String correo = scanner.nextLine();
                System.out.print("ID de carrera: ");
                String carrera = scanner.nextLine();
                System.out.print("Estado: ");
                String estado = scanner.nextLine();

                System.out.println("Datos del estudiante ingresados: "
                        + codigo + " - " + nombres + " - " + apellidos);
                break;
            case "2":
                System.out.println("Listado de estudiantes.");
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

