
import java.util.Date;

public class PeriodoAcademico {

    private int idPeriodo;
    private String nombre;
    private Date fechaInicio;
    private Date fechaFin;
    private String estado;

    public PeriodoAcademico(int idPeriodo, String nombre,
                            Date fechaInicio, Date fechaFin,
                            String estado) {
        this.idPeriodo = idPeriodo;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public int getIdPeriodo() { return idPeriodo; }
    public String getNombre() { return nombre; }
    public Date getFechaInicio() { return fechaInicio; }
    public Date getFechaFin() { return fechaFin; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
