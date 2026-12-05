package atividades;

import classesatributos.Tempo;

public class AtividadeExtra extends Atividade {

    protected String prazo;

    public AtividadeExtra(String nome, Tempo tempoReservado) {
        super(nome, tempoReservado);
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }
}
