package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class AtividadeExtra extends Atividade {

    @Serial
    private static final long serialVersionUID = 1L;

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
