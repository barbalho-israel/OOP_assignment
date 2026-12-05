package atividades;

import classesatributos.Tempo;
import classesatributos.Local;

public class ArteMarcial extends AtividadeFisica implements Feedback {

    private Local dojo;

    public ArteMarcial(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade, Local dojo) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
        this.dojo = dojo;
    }

    public Local getDojo() {
        return dojo;
    }

    public void setDojo(Local dojo) {
        this.dojo = dojo;
    }

    @Override
    public void feedbackAtividade(String feedback) {
        super.feedbackAtividade(feedback);
    }
}
