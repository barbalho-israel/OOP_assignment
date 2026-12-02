public class Aerobica extends AtividadeFisica implements Feedback {

    private double fcMedia;

    public Aerobica(String nome, Tempo tempoReservado, double kcalPorHora, int prioridade) {
        super(nome, tempoReservado, kcalPorHora, prioridade);
    }

    public void setDificuldadeBaseFcMedia() {
    }

    @Override
    public void feedbackAtividade(String feedback) {
    }
}
