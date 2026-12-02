public abstract class Alimento {

    protected String nome;
    protected int calorias; // kcal
    protected double massa; // g
    protected double custoMedio;
    protected String descricao;

    public abstract void getProporcoes();

    public void macrosFaltantes() {
    }
}
