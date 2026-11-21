import java.util.Date;

public class HistorialNota {
    private int idHistorial;
    private int idNota;
    private double valorAnterior;
    private double valorNuevo;
    private int idUsuario;
    private Date fechaCambio;
    private String motivo;

    public HistorialNota(int idHistorial, int idNota,
            double valorAnterior, double valorNuevo,
            int idUsuario, Date fechaCambio, String motivo) {
        this.idHistorial = idHistorial;
        this.idNota = idNota;
        this.valorAnterior = valorAnterior;
        this.valorNuevo = valorNuevo;
        this.idUsuario = idUsuario;
        this.fechaCambio = fechaCambio;
        this.motivo = motivo;
    }

    public int getIdHistorial() {
        return idHistorial;
    }

    public int getIdNota() {
        return idNota;
    }

    public double getValorAnterior() {
        return valorAnterior;
    }

    public double getValorNuevo() {
        return valorNuevo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public Date getFechaCambio() {
        return fechaCambio;
    }

    public String getMotivo() {
        return motivo;
    }
}