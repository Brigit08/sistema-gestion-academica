
import java.util.Date;

public class Constancia {

    private int idConstancia;
    private String codigoEstudiante;
    private String tipo;
    private Date fechaEmision;
    private String descripcion;

    public Constancia(int idConstancia, String codigoEstudiante,
                      String tipo, Date fechaEmision,
                      String descripcion) {
        this.idConstancia = idConstancia;
        this.codigoEstudiante = codigoEstudiante;
        this.tipo = tipo;
        this.fechaEmision = fechaEmision;
        this.descripcion = descripcion;
    }

    public int getIdConstancia() { return idConstancia; }
    public String getCodigoEstudiante() { return codigoEstudiante; }
    public String getTipo() { return tipo; }
    public Date getFechaEmision() { return fechaEmision; }
    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
