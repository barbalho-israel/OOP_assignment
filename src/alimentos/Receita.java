package alimentos;

import classesatributos.Tempo;

import java.util.ArrayList;

public class Receita extends Alimento {

    private ArrayList<Ingrediente> ingredientes;
    private Tempo tempoDePreparo;
    private String nivel;

    public Receita(String nome, String descricao, String diaDaSemana, double inicioDoPreparo, double tempoDePreparo){
        super(nome, 0, 0, 0, descricao);
        ingredientes = new ArrayList<>();
        this.tempoDePreparo = new Tempo(diaDaSemana, inicioDoPreparo);
        this.tempoDePreparo.setFimBaseMinutos(tempoDePreparo);
    }

    @Override
    public String getProporcoes() {
        if(ingredientes.isEmpty()) return "\nNenhum ingrediente adicionado!!!\n";
        String resultado = "";
        for(Ingrediente i : ingredientes){
            resultado += i.getProporcoes() + "\n";
        }
        resultado += String.format("Total: %s kcal/ %s de carbo/%s de gordura/%s de proteina/g", calorias/massa,getCarbo()/massa,getGordura()/massa,getProteinas()/massa);
        return resultado;
    }

    @Override 
    public double getProteinas() {
        double total = 0;
        for (Ingrediente i : ingredientes) {
            total += i.proteinas;
        }
        return total;
    }

    @Override 
    public double getCarbo() {
        double total = 0;
        for (Ingrediente i : ingredientes) {
            total += i.carbo;
        }
        return total;
    }

    @Override 
    public double getGordura() {
        double total = 0;
        for (Ingrediente i : ingredientes) {
            total += i.gordura;
        }
        return total;
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public Tempo getTempoDePreparo() {
        return tempoDePreparo;
    }

    public String getNivel() {
        return nivel;
    }
    
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void removerIngrediente(Ingrediente ingrediente) {
        massa -= ingrediente.massa;
        calorias -= ingrediente.calorias;
        custoMedio -= ingrediente.custoMedio;
        ingredientes.remove(ingrediente);
    }

    public void addIngrediente(Ingrediente ingrediente) {
        massa += ingrediente.massa;
        calorias += ingrediente.calorias;
        custoMedio += ingrediente.custoMedio;
        ingredientes.add(ingrediente);
    }
}
