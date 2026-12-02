public class Musculacao extends AtividadeFisica implements Feedback {

    private Local academia;
    private int series;
    private int repeticoes;

    public Musculacao(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade, Local academia) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    @Override
    public void feedbackAtividade(String feedback) {
    }
}
