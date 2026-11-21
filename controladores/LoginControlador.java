
import java.util.List;

public class LoginControlador {

    private List<Usuario> usuarios;

    public LoginControlador(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public Usuario iniciarSesion(String nombreUsuario,
                                 String contrasena) {

        if (nombreUsuario == null || contrasena == null) {
            return null;
        }

        for (Usuario usuario : usuarios) {

            if (usuario.getUsuario().equals(nombreUsuario)
                && usuario.getContrasena().equals(contrasena)
                && usuario.getEstado().equalsIgnoreCase("ACTIVO")) {

                return usuario;
            }
        }

        return null;
    }

    public String registrarUsuario(Usuario nuevoUsuario) {

        for (Usuario usuario : usuarios) {
            if (usuario.getUsuario().equalsIgnoreCase(
                    nuevoUsuario.getUsuario())) {
                return "El nombre de usuario ya existe.";
            }
        }

        usuarios.add(nuevoUsuario);
        return "Usuario registrado correctamente.";
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }
}
