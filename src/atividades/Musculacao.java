package atividades;

import classesatributos.Tempo;
import classesatributos.Local;
import java.io.Serial;

public class Musculacao extends AtividadeFisica implements Feedback {

    @Serial
    private static final long serialVersionUID = 1L;

    private Local academia;
    private int series;
    private int repeticoes;

    public Musculacao(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade, Local academia) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
        this.academia = academia;
    }

    public Local getAcademia() {
        return academia;
    }

    public void setAcademia(Local academia) {
        this.academia = academia;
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
