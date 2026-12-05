package alimentos;

public class Gordura extends Ingrediente {

    private String gorduraTipo;

    public Gordura(String nome, int kcal, double grama, double custoMedio, String descricao,double percCarbo, double percGordura, double percProteina, String fonte, boolean gorduraSturada){
        super(nome, kcal, grama, custoMedio, descricao, percCarbo, percGordura, percProteina, fonte);
        gorduraTipo = gorduraSturada? "Saturada" : "Insaturada";
    }

    @Override
    public double getFoco() {
        return gordura;
    }

    public String getGorduraTipo() {
        return gorduraTipo;
    }

    public String riscoLDL(){
        return gorduraTipo == "Saturada" ? "Alto" : "Baixo-nulo";
    }
}
