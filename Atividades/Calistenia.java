public class Calistenia extends AtividadeFisica implements Feedback {

    private int series;
    private int repeticoes;

    public Calistenia(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    @Override
    public void feedbackAtividade(String feedback) {
    }
}
