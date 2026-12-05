package classesatributos;

import java.io.Serial;
import java.io.Serializable;

public class Tempo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String dia;
    private double inicioHora;
    private double fimHora;
    private double minutos;

    public Tempo(String diaSemana, double horarioDeInicio) {
        dia = diaSemana;
        inicioHora = horarioDeInicio;
    }

    public String getDia() {
        return dia;
    }
    public double getInicioHora() {
        return inicioHora;
    }
    public double getFimHora() {
        return fimHora;
    }
    public double getMinutos() {
        return minutos;
    }

    private void setMinutos(double minutos) {
        this.minutos = minutos;
    }
    private void setFimHora(double fimHora) {
        this.fimHora = fimHora;
    }

    public void setFimBaseMinutos(double minutos) {
        if(inicioHora + (minutos / 60) > 24) throw new IllegalArgumentException("Intinerario maior que 24 horas");
        setMinutos(minutos);
        fimHora = inicioHora + (minutos / 60);
    }
    public void setMinutosBaseFim(double fimHora){
        if(fimHora > 24) throw new IllegalArgumentException("Intinerario maior que 24 horas");
        setFimHora(fimHora);
        minutos = (fimHora - inicioHora) * 60;
    }
}
