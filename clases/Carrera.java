
public class Carrera {

    private int idCarrera;
    private String nombre;
    private int idFacultad;
    private String estado;

    public Carrera(int idCarrera, String nombre,
                   int idFacultad, String estado) {
        this.idCarrera = idCarrera;
        this.nombre = nombre;
        this.idFacultad = idFacultad;
        this.estado = estado;
    }

    public int getIdCarrera() { return idCarrera; }
    public String getNombre() { return nombre; }
    public int getIdFacultad() { return idFacultad; }
    public String getEstado() { return estado; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEstado(String estado) { this.estado = estado; }
}
