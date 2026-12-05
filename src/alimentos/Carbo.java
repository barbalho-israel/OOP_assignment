package alimentos;

public class Carbo extends Ingrediente {

    private double fibras;

    public Carbo(String nome, int kcal, double grama, double custoMedio, String descricao,double percCarbo, double percGordura, double percProteina, String fonte, double percFibras){
        super(nome, kcal, grama, custoMedio, descricao, percCarbo, percGordura, percProteina, fonte);
        fibras = percFibras * grama;
    }
    
    @Override
    public double getFoco() {
        return carbo;
    }

    public double getFibras() {
        return fibras;
    }

    public double carboPorFibra() {
        return carbo/fibras;
    }
}
