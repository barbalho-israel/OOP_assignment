package atividades;

import classesatributos.Tempo;
import java.io.Serial;

public class Projeto extends AtividadeExtra {

    @Serial
    private static final long serialVersionUID = 1L;

    private int numeroDePessoas;
    private String concluido;
    private String faltante;

    public Projeto(String nome, Tempo tempoReservado) {
        super(nome, tempoReservado);
    }

    public int getNumeroDePessoas() {
        return numeroDePessoas;
    }

    public void setNumeroDePessoas(int numeroDePessoas) {
        this.numeroDePessoas = numeroDePessoas;
    }

    public String getConcluido() {
        return concluido;
    }

    public void setConcluido(String concluido) {
        this.concluido = concluido;
    }

    public String getFaltante() {
        return faltante;
    }

    public void setFaltante(String faltante) {
        this.faltante = faltante;
    }
}
