package atividades;

import classesatributos.Tempo;

public class LazerTempoLivre extends AtividadeExtra {

    private double custoExtra;

    public LazerTempoLivre(String nome, Tempo tempoReservado) {
        super(nome, tempoReservado);
    }

    public double getCustoExtra() {
        return custoExtra;
    }

    public void setCustoExtra(double custoExtra) {
        this.custoExtra = custoExtra;
    }
}
