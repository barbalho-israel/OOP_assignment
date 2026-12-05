package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class Aerobica extends AtividadeFisica implements Feedback {

    @Serial
    private static final long serialVersionUID = 1L;

    private double fcMedia;

    public Aerobica(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    public double getFcMedia() {
        return fcMedia;
    }

    public void setFcMedia(double fcMedia) {
        this.fcMedia = fcMedia;
    }

    public void setDificuldadeBaseFcardMedia() {
        if (fcMedia < 100) {
            nivel = "Baixa";
        } else if (fcMedia < 150) {
            nivel = "Moderada";
        } else {
            nivel = "Alta";
        }
    }

    @Override
    public void feedbackAtividade(String feedback) {
        super.feedbackAtividade(feedback);
    }
}
