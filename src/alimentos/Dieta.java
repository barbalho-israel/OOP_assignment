package alimentos;

import java.util.ArrayList;

public class Dieta {

    private ArrayList<Alimento> alimentos;

    public Dieta(){
        alimentos = new ArrayList<>();
    }

    public ArrayList<Alimento> getReceitas() {
        return alimentos;
    }

    public void addElemento(Receita receita) {
        alimentos.add(receita);
    }

    public void removeElemento(Receita receita) {
        alimentos.remove(receita);
    }

    public void macrosFaltantes(double carboDiario, double proteinaDiaria, double gorduraDiaria) {
        for(Alimento a : alimentos){
            carboDiario -= a.getCarbo();
            proteinaDiaria -= a.getProteinas();
            gorduraDiaria -= a.getGordura();
        }
        System.out.println(String.format("Faltam (g): %s Carboitrados, %s Proteinas, %s Gorduras",carboDiario,proteinaDiaria,gorduraDiaria));
    }
}
