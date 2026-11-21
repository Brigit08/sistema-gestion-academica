
import java.util.Scanner;

public class Login {

    private Scanner scanner;

    public Login() {
        scanner = new Scanner(System.in);
    }

    public void mostrar() {
        System.out.println("\n========== INICIO DE SESION ==========");
        
        System.out.print("Usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Contrasena: ");
        String contrasena = scanner.nextLine();

        System.out.println("\nDatos ingresados correctamente.");
        System.out.println("Usuario: " + usuario);

        System.out.println("======================================");
    }
}
