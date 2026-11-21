
import java.util.Date;

public class Asistencia {

    private int idAsistencia;
    private String codigoEstudiante;
    private int idSeccion;
    private Date fecha;
    private String estado;
    private String observacion;

    public Asistencia(int idAsistencia, String codigoEstudiante,
                      int idSeccion, Date fecha,
                      String estado, String observacion) {
        this.idAsistencia = idAsistencia;
        this.codigoEstudiante = codigoEstudiante;
        this.idSeccion = idSeccion;
        this.fecha = fecha;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getIdAsistencia() { return idAsistencia; }
    public String getCodigoEstudiante() { return codigoEstudiante; }
    public int getIdSeccion() { return idSeccion; }
    public Date getFecha() { return fecha; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
