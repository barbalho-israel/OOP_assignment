package alimentos;

public abstract class Alimento {

    protected String nome;
    protected int calorias; // kcal
    protected double massa; // g
    protected double custoMedio;
    protected String descricao;

    public Alimento(String nome, int kcal, double gramas, double custoMedio, String descricao){
        this.nome = nome;
        calorias = kcal;
        massa = gramas;
        this.custoMedio = custoMedio;
        this.descricao = descricao;
    }

    public abstract String getProporcoes();
    public abstract double getCarbo();
    public abstract double getGordura();
    public abstract double getProteinas();

    public int getCalorias() {
        return calorias;
    }
    public double getMassa() {
        return massa;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getCustoMedio() {
        return custoMedio;
    }
}
