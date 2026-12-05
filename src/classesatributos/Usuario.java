package classesatributos;

import atividades.Atividade;
import alimentos.Dieta;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Usuario {

    private String nome;
    private double renda;
    private double massa;
    private double altura;
    private int idade;
    private char sexo;
    private ArrayList<Atividade> atividades;
    private ArrayList<Dieta> dieta;

    public Usuario(String nome, double renda, double massa, double altura, int idade, char sexo) {
        this.nome = nome;
        this.renda = renda;
        this.massa = massa;
        this.altura = altura;
        this.idade = idade;
        this.sexo = Character.toUpperCase(sexo);
        this.atividades = new ArrayList<>();
        this.dieta = new ArrayList<>();
    }

    public double calcularIMC() {
        if (altura <= 0) {
            return 0.0;
        }
        return massa / (altura * altura);
    }

    public String classificarIMC() {
        double imc = calcularIMC();
        if (imc == 0.0) {
            return "Dados inválidos";
        } else if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }

    public double calcularPercentualGordura() {
        double imc = calcularIMC();
        if (imc == 0.0) {
            return 0.0;
        }
        int fatorSexo;
        if (sexo == 'M') {
            fatorSexo = 1;
        } else if (sexo == 'F') {
            fatorSexo = 0;
        } else {
            return 0.0;
        }
        return (1.20 * imc) + (0.23 * idade) - (10.8 * fatorSexo) - 5.4;
    }

    public double calcularTMB() {
        double alturaCm = altura * 100.0;
        double base = (10.0 * massa) + (6.25 * alturaCm) - (5.0 * idade);
        if (sexo == 'M') {
            return base + 5;
        } else if (sexo == 'F') {
            return base - 161;
        } else {
            return 0.0;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getRenda() {
        return renda;
    }

    public double getMassa() {
        return massa;
    }

    public double getAltura() {
        return altura;
    }

    public int getIdade() {
        return idade;
    }

    public char getSexo() {
        return sexo;
    }

    public ArrayList<Atividade> getAtividades() {
        return new ArrayList<>(atividades);
    }

    public ArrayList<Dieta> getDieta() {
        return dieta;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRenda(double renda) {
        this.renda = renda;
    }

    public void setMassa(double massa) {
        this.massa = massa;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSexo(char sexo) {
        this.sexo = Character.toUpperCase(sexo);
    }

    public void setAtividades(ArrayList<Atividade> atividades) {
        ArrayList<Atividade> copia = new ArrayList<>(Objects.requireNonNull(
                atividades, "A lista de atividades não pode ser null."));
        if (copia.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("A lista não pode conter atividade null.");
        }
        this.atividades = copia;
    }

    public void adicionarAtividade(Atividade atividade) {
        atividades.add(Objects.requireNonNull(atividade, "A atividade não pode ser null."));
    }

    public List<Atividade> listarAtividades() {
        return List.copyOf(atividades);
    }

    public Optional<Atividade> buscarAtividadePorId(UUID id) {
        Objects.requireNonNull(id, "O ID da atividade não pode ser null.");
        return atividades.stream()
                .filter(atividade -> atividade.getId().equals(id))
                .findFirst();
    }

    public boolean removerAtividade(UUID id) {
        Objects.requireNonNull(id, "O ID da atividade não pode ser null.");
        return atividades.removeIf(atividade -> atividade.getId().equals(id));
    }

    public void setDieta(ArrayList<Dieta> dieta) {
        this.dieta = dieta;
    }

    public void printers() {
        System.out.println("=== Dados do Usuário ===");
        System.out.println("Nome: " + nome);
        System.out.println("Renda: R$ " + renda);
        System.out.println("Massa: " + massa + " kg | Altura: " + altura + " m");
        System.out.println("IMC: " + calcularIMC() + " (" + classificarIMC() + ")");
        System.out.println("Gordura Corporal Estimada: " + calcularPercentualGordura() + "%");
        System.out.println("Taxa Metabólica Basal (TMB): " + calcularTMB() + " kcal/dia");
        System.out.println("Atividades registradas: " + atividades.size());
        System.out.println("Dietas registradas: " + dieta.size());
    }

    public <T> void addList(ArrayList<T> lista, T elemento) {
        if (lista != null && elemento != null) {
            lista.add(elemento);
        }
    }

    public <T> void removeList(ArrayList<T> lista, T elemento) {
        if (lista != null) {
            lista.remove(elemento);
        }
    }

    public <T> void atualizarList(ArrayList<T> lista, int indice, T novoElemento) {
        if (lista != null && indice >= 0 && indice < lista.size() && novoElemento != null) {
            lista.set(indice, novoElemento);
        }
    }
}
