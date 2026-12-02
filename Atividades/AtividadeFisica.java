public class AtividadeFisica extends Atividade {

    protected double kcalPorHora;
    protected int prioridade;
    protected boolean cumprida;

    public AtividadeFisica(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado);
    }

    public void getters() {
    }

    public void calcularDificuldade() {
    }
}
