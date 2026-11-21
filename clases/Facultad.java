
public class Facultad {

    private int idFacultad;
    private String nombre;
    private String descripcion;
    private String estado;

    public Facultad(int idFacultad, String nombre,
                    String descripcion, String estado) {
        this.idFacultad = idFacultad;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public int getIdFacultad() { return idFacultad; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getEstado() { return estado; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setEstado(String estado) { this.estado = estado; }
}
