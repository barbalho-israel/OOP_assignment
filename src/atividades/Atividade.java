package atividades;

import classesatributos.Tempo;

public class Atividade {

    protected Tempo tempoReservado;
    protected String nome;
    protected String descricao;
    protected String tipo;
    protected String nivel;
    protected boolean cumprida;

    public Atividade(String nome, Tempo tempoReservado) {
        this.nome = nome;
        this.tempoReservado = tempoReservado;
        this.descricao = "";
        this.tipo = getClass().getSimpleName();
        this.nivel = "Não definido";
        this.cumprida = false;
    }

    public Tempo getTempoReservado() {
        return tempoReservado;
    }

    public void setTempoReservado(Tempo tempoReservado) {
        this.tempoReservado = tempoReservado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public boolean isCumprida() {
        return cumprida;
    }

    public boolean getCumprida() {
        return cumprida;
    }

    public void setCumprida(boolean cumprida) {
        this.cumprida = cumprida;
    }

    public void atualizarStatus() {
        cumprida = !cumprida;
    }

    public void atualizarDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }
}
