package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class OutrasMetas extends AtividadeExtra {

    @Serial
    private static final long serialVersionUID = 1L;

    private String beneficios;
    private String progressoTotal;

    public OutrasMetas(String nome, Tempo tempoReservado) {
        super(nome, tempoReservado);
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    public String getProgressoTotal() {
        return progressoTotal;
    }

    public void setProgressoTotal(String progressoTotal) {
        this.progressoTotal = progressoTotal;
    }
}
