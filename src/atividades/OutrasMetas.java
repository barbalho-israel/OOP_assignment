package atividades;

import classesatributos.Tempo;

public class OutrasMetas extends AtividadeExtra {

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
