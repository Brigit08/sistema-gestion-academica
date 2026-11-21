
public class Aula {

    private int idAula;
    private String codigo;
    private String nombre;
    private int capacidad;
    private String ubicacion;
    private String estado;

    public Aula(int idAula, String codigo, String nombre,
                int capacidad, String ubicacion, String estado) {
        this.idAula = idAula;
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public int getIdAula() { return idAula; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public String getUbicacion() { return ubicacion; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
