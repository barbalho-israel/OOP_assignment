public class ArteMarcial extends AtividadeFisica implements Feedback {

    private Local dojo;

    public ArteMarcial(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade, Local dojo) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    @Override
    public void feedbackAtividade(String feedback) {
    }
}
