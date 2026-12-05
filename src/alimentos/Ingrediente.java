package alimentos;

import classesatributos.Local;

import java.util.ArrayList;

public abstract class Ingrediente extends Alimento {

    protected double proteinas;
    protected double carbo;
    protected double gordura;
    protected String tipo;
    protected ArrayList<Local> mercados;
    protected String fonte;

    public Ingrediente(String nome, int kcal, double grama, double custoMedio, String descricao,double percCarbo, double percGordura, double percProteina, String fonte){
        super(nome, kcal, grama, custoMedio, descricao);
        if (grama <= 0) throw new IllegalArgumentException("Incerção de Grama negativa ou nula");
        if (kcal <= 0) throw new IllegalArgumentException("Incerção de Calorias negativa ou nula");
        if (percCarbo + percGordura + percProteina > 1)throw new IllegalArgumentException("Soma de percentuais acima de 100%");
        if (percCarbo < 0 || percGordura < 0 || percProteina < 0)throw new IllegalArgumentException("Incerção de um percentual negativo");
        this.carbo = percCarbo * grama;
        this.gordura = percGordura * grama;
        this.proteinas = percProteina * grama;
        this.fonte = fonte;
        setTipo();
        mercados = new ArrayList<>();
    }
    
    // Getters
    @Override 
    public double getCarbo() {
        return carbo;
    }

    @Override 
    public double getGordura() {
        return gordura;
    }

    @Override 
    public double getProteinas() {
        return proteinas;
    }
    public String getTipo() {
        return tipo;
    }
    public ArrayList<Local> getMercados() {
        return mercados;
    }
    public String getFonte() {
        return fonte;
    }
    public void setTipo() {
        tipo = this.getClass().getSimpleName();
    }
    
    public void addMercado(Local mercado){
        mercados.add(mercado);   
    }
    public void removeMercado(Local mercado){
        mercados.remove(mercado);
    }

    public abstract double getFoco();

    public double focoPorGrama() {
        return getFoco() / massa;
    }

    public double focoPorKcal() {
        return getFoco() / calorias;
    }

    public double kcalPorFoco() {
        return calorias / getFoco();
    }

    public double focoPorReal() {
        if(custoMedio == 0.0) throw new IllegalArgumentException(nome + " é gratuito");
        return getFoco() / custoMedio;
    }

    @Override
    public String getProporcoes() {
        return String.format("%s (%s): %s kcal/%s de carbo/%s de gordura/%s de proteina/g",nome,tipo,calorias/massa,carbo/massa, gordura/massa, proteinas/massa);
    }
}
