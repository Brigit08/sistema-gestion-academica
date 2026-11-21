
public class Docente {

    private int idDocente;
    private String nombres;
    private String apellidos;
    private String dni;
    private String correo;
    private String especialidad;
    private String estado;

    public Docente(int idDocente, String nombres,
                   String apellidos, String dni,
                   String correo, String especialidad,
                   String estado) {
        this.idDocente = idDocente;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.dni = dni;
        this.correo = correo;
        this.especialidad = especialidad;
        this.estado = estado;
    }

    public int getIdDocente() { return idDocente; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDni() { return dni; }
    public String getCorreo() { return correo; }
    public String getEspecialidad() { return especialidad; }
    public String getEstado() { return estado; }

    public void setCorreo(String correo) { this.correo = correo; }
    public void setEstado(String estado) { this.estado = estado; }
}
