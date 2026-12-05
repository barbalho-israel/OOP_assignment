package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class AtividadeFisica extends Atividade implements Feedback {

    @Serial
    private static final long serialVersionUID = 1L;

    protected double kcalPorHora;
    protected int prioridade;
    protected String feedback;

    public AtividadeFisica(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado);
        this.kcalPorHora = kcalPorHora;
        this.prioridade = prioridade;
        this.feedback = "";
    }

    public double getKcalPorHora() {
        return kcalPorHora;
    }

    public void setKcalPorHora(double kcalPorHora) {
        this.kcalPorHora = kcalPorHora;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void calcularDificuldade() {
        if (kcalPorHora < 200 && prioridade <= 2) {
            nivel = "Baixa";
        } else if (kcalPorHora < 500 && prioridade <= 4) {
            nivel = "Moderada";
        } else {
            nivel = "Alta";
        }
    }

    @Override
    public void feedbackAtividade(String feedback) {
        this.feedback = feedback;
    }
}
