package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class Calistenia extends AtividadeFisica implements Feedback {

    @Serial
    private static final long serialVersionUID = 1L;

    private int series;
    private int repeticoes;

    public Calistenia(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    @Override
    public void feedbackAtividade(String feedback) {
        super.feedbackAtividade(feedback);
    }
}
