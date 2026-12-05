package alimentos;

import java.util.ArrayList;

public class Proteina extends Ingrediente {

    private ArrayList<String> aminoacidos;

    public Proteina(String nome, int kcal, double grama, double custoMedio, String descricao,double percCarbo, double percGordura, double percProteina, String fonte){
        super(nome, kcal, grama, custoMedio, descricao, percCarbo, percGordura, percProteina, fonte);
    }

    public void setAminoacidos(ArrayList<String> aminoacidos) {
        this.aminoacidos = aminoacidos;
    }

    @Override
    public double getFoco() {
        return proteinas;
    }
    
    public ArrayList<String> getAminoacidos() {
        return aminoacidos;
    }
}
