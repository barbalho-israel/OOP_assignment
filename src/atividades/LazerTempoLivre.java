package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class LazerTempoLivre extends AtividadeExtra {

    @Serial
    private static final long serialVersionUID = 1L;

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
