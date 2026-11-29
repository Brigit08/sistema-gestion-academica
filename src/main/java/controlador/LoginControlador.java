package controlador;

import modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class LoginControlador {

    private final List<Usuario> usuarios;
    private Usuario usuarioActual;

    public LoginControlador() {
        this(new ArrayList<>());
    }

    public LoginControlador(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public void agregarUsuario(Usuario usuario) {
        if (usuario != null && buscar(usuario.getUsername()) == null) {
            usuarios.add(usuario);
        }
    }

    public Usuario iniciarSesion(String username, String clave) {
        if (username == null || username.isBlank() || clave == null || clave.isBlank()) {
            return null;
        }
        Usuario usuario = buscar(username.trim());
        if (usuario == null || !usuario.isActivo()
                || !usuario.getPasswordHash().equals(clave)) {
            return null;
        }
        usuarioActual = usuario;
        return usuario;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void cerrarSesion() {
        usuarioActual = null;
    }

    private Usuario buscar(String username) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equalsIgnoreCase(username)) {
                return usuario;
            }
        }
        return null;
    }
}
