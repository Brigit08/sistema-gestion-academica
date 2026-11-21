
public class Usuario {

    private int idUsuario;
    private String usuario;
    private String contrasena;
    private String rol;
    private String estado;

    public Usuario(int idUsuario, String usuario,
                   String contrasena, String rol,
                   String estado) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.estado = estado;
    }

    public int getIdUsuario() { return idUsuario; }
    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
    public String getRol() { return rol; }
    public String getEstado() { return estado; }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
