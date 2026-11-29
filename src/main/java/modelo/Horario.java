package modelo;

import java.sql.Time;

public class Horario {

    private int idHorario;
    private int idSeccion;
    private int idAula;
    private String diaSemana;
    private Time  horaInicio;
    private Time horaFin;

    public Horario() {
    }

    public Horario(int idHorario, int idSeccion, int idAula, String diaSemana, Time horaInicio, Time horaFin) {
        this.idHorario = idHorario;
        this.idSeccion = idSeccion;
        this.idAula = idAula;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public int getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(int idSeccion) {
        this.idSeccion = idSeccion;
    }

    public int getIdAula() {
        return idAula;
    }

    public void setIdAula(int idAula) {
        this.idAula = idAula;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }
}
