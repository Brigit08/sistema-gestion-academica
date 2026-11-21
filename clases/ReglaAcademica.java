
public class ReglaAcademica {

    private int idRegla;
    private String nombre;
    private String descripcion;
    private double valor;
    private boolean activa;

    public ReglaAcademica(int idRegla, String nombre,
                          String descripcion, double valor,
                          boolean activa) {
        this.idRegla = idRegla;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.valor = valor;
        this.activa = activa;
    }

    public int getIdRegla() { return idRegla; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getValor() { return valor; }
    public boolean isActiva() { return activa; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setValor(double valor) { this.valor = valor; }
    public void setActiva(boolean activa) { this.activa = activa; }
}
