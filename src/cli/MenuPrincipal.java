
package cli;

import atividades.Aerobica;
import atividades.ArteMarcial;
import atividades.Atividade;
import atividades.AtividadeExtra;
import atividades.AtividadeFisica;
import atividades.Calistenia;
import atividades.LazerTempoLivre;
import atividades.Musculacao;
import atividades.OutrasMetas;
import atividades.Projeto;
import alimentos.Alimento;
import alimentos.Carbo;
import alimentos.Dieta;
import alimentos.Gordura;
import alimentos.Ingrediente;
import alimentos.Proteina;
import alimentos.Receita;
import classesatributos.Local;
import classesatributos.Tempo;
import classesatributos.Usuario;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;
import persistencia.PersistenciaAtividade;
import persistencia.PersistenciaUsuario;

public class MenuPrincipal {

    private final Scanner scanner;
    private final PersistenciaUsuario persistencia;
    private final PersistenciaAtividade persistenciaAtividade;
    private final ArrayList<Atividade> atividadesSemPersonagem;
    private final Dieta dietaDaSessao;
    private Usuario usuario;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.persistencia = new PersistenciaUsuario();
        this.persistenciaAtividade = new PersistenciaAtividade();
        this.atividadesSemPersonagem = new ArrayList<>();
        this.dietaDaSessao = new Dieta();

        try {
            Optional<Usuario> salvo = persistencia.carregar();
            usuario = salvo.orElse(null);
        } catch (IOException e) {
            System.out.println("Erro ao carregar personagem: " + e.getMessage());
            usuario = null;
        }

        try {
            List<Atividade> atividadesSalvas = persistenciaAtividade.carregar();
            if (usuario == null) {
                atividadesSemPersonagem.addAll(atividadesSalvas);
            } else {
                usuario.setAtividades(new ArrayList<>(atividadesSalvas));
            }
        } catch (IOException e) {
            String detalhe = e instanceof EOFException
                    ? "fim inesperado do arquivo"
                    : e.getMessage();
            System.out.println("Erro ao carregar atividades (" + e.getClass().getSimpleName()
                    + "): " + detalhe);
            e.printStackTrace(System.out);
        }
    }

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n====================================");
            System.out.println("             QUEST SYSTEM");
            System.out.println("====================================");
            System.out.println("1 - Meu personagem");
            System.out.println("2 - Atividades e hábitos");
            System.out.println("3 - Alimentação");
            System.out.println("4 - Saúde e progresso");
            System.out.println("0 - Sair");
            System.out.println("====================================");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> menuPersonagem();
                case 2 -> menuAtividades();
                case 3 -> menuAlimentacao();
                case 4 -> menuSaudeProgresso();
                case 0 -> System.out.println("Encerrando Quest System...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }

    private void menuPersonagem() {
        int opcao;

        do {
            System.out.println("\n========== MEU PERSONAGEM ==========");
            System.out.println("1 - Cadastrar / atualizar personagem");
            System.out.println("2 - Visualizar personagem");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> cadastrarPersonagem();
                case 2 -> visualizarPersonagem();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private void menuSaudeProgresso() {
        if (usuario == null) {
            System.out.println("\nNenhum personagem cadastrado. Cadastre um personagem primeiro.");
            return;
        }

        int opcao;
        do {
            System.out.println("\n========== SAÚDE E PROGRESSO ==========");
            System.out.println("1 - Exibir indicadores atuais");
            System.out.println("2 - Atualizar peso atual");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro();
            switch (opcao) {
                case 1 -> exibirIndicadoresSaude();
                case 2 -> atualizarPesoAtual();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void menuAlimentacao() {
        int opcao;
        do {
            System.out.println("\n========== ALIMENTAÇÃO ==========");
            System.out.println("1 - Cadastrar refeição");
            System.out.println("2 - Listar refeições");
            System.out.println("3 - Consultar refeição");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro();
            switch (opcao) {
                case 1 -> cadastrarRefeicao();
                case 2 -> listarRefeicoes();
                case 3 -> consultarRefeicao();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private Dieta dietaAlimentacaoAtual() {
        if (usuario == null) {
            return dietaDaSessao;
        }
        if (usuario.getDieta().isEmpty()) {
            usuario.getDieta().add(dietaDaSessao);
        }
        return usuario.getDieta().get(0);
    }

    private void cadastrarRefeicao() {
        System.out.println("\n========== CADASTRAR REFEIÇÃO ==========");
        String nome = lerTextoObrigatorio("Nome da refeição: ");
        String descricao = lerTextoOpcional("Descrição (opcional): ");
        Receita receita = new Receita(nome, descricao, "Não informado", 0, 0);

        int adicionar;
        do {
            System.out.println("1 - Adicionar ingrediente");
            System.out.println("0 - Finalizar refeição");
            adicionar = lerInteiro();
            if (adicionar == 1) {
                try {
                    receita.addIngrediente(lerIngrediente());
                } catch (IllegalArgumentException e) {
                    System.out.println("Ingrediente inválido: " + e.getMessage());
                }
            } else if (adicionar != 0) {
                System.out.println("Opção inválida.");
            }
        } while (adicionar != 0);

        dietaAlimentacaoAtual().addElemento(receita);
        System.out.println("Refeição cadastrada.");
    }

    private Ingrediente lerIngrediente() {
        System.out.println("Tipo: 1 - Carboidrato, 2 - Proteína, 3 - Gordura");
        int tipo = lerInteiro();
        if (tipo < 1 || tipo > 3) {
            throw new IllegalArgumentException("tipo não reconhecido.");
        }

        String nome = lerTextoObrigatorio("Nome do ingrediente: ");
        String descricao = lerTextoOpcional("Descrição (opcional): ");
        int calorias = lerInteiroMinimo("Calorias (kcal): ", 1);
        double massa = lerDouble("Massa (g): ", 0.01);
        double custo = lerDouble("Custo (R$): ", 0);
        double carbo = lerDouble("Carboidratos (g): ", 0);
        double gordura = lerDouble("Gorduras (g): ", 0);
        double proteina = lerDouble("Proteínas (g): ", 0);
        if (carbo + gordura + proteina > massa) {
            throw new IllegalArgumentException("a soma dos macronutrientes não pode exceder a massa.");
        }
        String fonte = lerTextoOpcional("Fonte (opcional): ");
        double fator = 1.0 / massa;

        return switch (tipo) {
            case 1 -> {
                double fibras = lerDouble("Fibras (g): ", 0);
                if (fibras > massa) {
                    throw new IllegalArgumentException("fibras não podem exceder a massa.");
                }
                yield new Carbo(nome, calorias, massa, custo, descricao,
                        carbo * fator, gordura * fator, proteina * fator, fonte, fibras * fator);
            }
            case 2 -> new Proteina(nome, calorias, massa, custo, descricao,
                    carbo * fator, gordura * fator, proteina * fator, fonte);
            case 3 -> {
                int saturada = lerOpcao("Gordura saturada? 1 - Sim, 2 - Não: ", 1, 2);
                yield new Gordura(nome, calorias, massa, custo, descricao,
                        carbo * fator, gordura * fator, proteina * fator, fonte, saturada == 1);
            }
            default -> throw new IllegalArgumentException("tipo não reconhecido.");
        };
    }

    private void listarRefeicoes() {
        List<Alimento> refeicoes = dietaAlimentacaoAtual().getReceitas();
        if (refeicoes.isEmpty()) {
            System.out.println("\nNenhuma refeição cadastrada nesta execução.");
            return;
        }
        System.out.println("\n========== REFEIÇÕES ==========");
        for (int i = 0; i < refeicoes.size(); i++) {
            Alimento refeicao = refeicoes.get(i);
            System.out.printf("%d - %s | %d kcal | %.2f g%n",
                    i + 1, refeicao.getNome(), refeicao.getCalorias(), refeicao.getMassa());
        }
    }

    private void consultarRefeicao() {
        List<Alimento> refeicoes = dietaAlimentacaoAtual().getReceitas();
        if (refeicoes.isEmpty()) {
            System.out.println("\nNenhuma refeição cadastrada nesta execução.");
            return;
        }
        listarRefeicoes();
        int indice = lerInteiroMinimo("Número da refeição: ", 1) - 1;
        if (indice >= refeicoes.size()) {
            System.out.println("Refeição não encontrada.");
            return;
        }

        Receita receita = (Receita) refeicoes.get(indice);
        System.out.println("\n========== DETALHES DA REFEIÇÃO ==========");
        System.out.println("Nome: " + receita.getNome());
        System.out.println("Descrição: " + receita.getDescricao());
        System.out.printf("Total: %d kcal | %.2f g | carboidratos %.2f g | gorduras %.2f g | proteínas %.2f g%n",
                receita.getCalorias(), receita.getMassa(), receita.getCarbo(),
                receita.getGordura(), receita.getProteinas());
        for (Ingrediente ingrediente : receita.getIngredientes()) {
            System.out.printf("- %s (%s): %d kcal, %.2f g; carboidratos %.2f g, gorduras %.2f g, proteínas %.2f g%n",
                    ingrediente.getNome(), ingrediente.getTipo(), ingrediente.getCalorias(),
                    ingrediente.getMassa(), ingrediente.getCarbo(), ingrediente.getGordura(),
                    ingrediente.getProteinas());
        }
    }

    private int lerInteiroMinimo(String mensagem, int minimo) {
        while (true) {
            System.out.print(mensagem);
            int valor = lerInteiro();
            if (valor >= minimo) {
                return valor;
            }
            System.out.println("Informe um inteiro maior ou igual a " + minimo + ".");
        }
    }

    private int lerOpcao(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            int valor = lerInteiro();
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("Escolha uma opção entre " + minimo + " e " + maximo + ".");
        }
    }

    private void exibirIndicadoresSaude() {
        System.out.println("\n========== INDICADORES ATUAIS ==========");
        System.out.printf("Peso atual: %.2f kg%n", usuario.getMassa());
        System.out.printf("Altura: %.2f m%n", usuario.getAltura());
        System.out.println("Idade: " + usuario.getIdade() + " anos");
        System.out.printf("IMC: %.2f (%s)%n", usuario.calcularIMC(), usuario.classificarIMC());
        System.out.printf("TMB: %.2f kcal/dia%n", usuario.calcularTMB());
        System.out.println("Indicadores informativos; não representam diagnóstico médico.");
    }

    private void atualizarPesoAtual() {
        double pesoAnterior = usuario.getMassa();
        double novoPeso = lerDouble("Novo peso atual (kg): ", 0.01);

        usuario.setMassa(novoPeso);
        try {
            persistencia.salvar(usuario);
            System.out.println("Peso atualizado e perfil salvo.");
        } catch (IOException e) {
            usuario.setMassa(pesoAnterior);
            System.out.println("Erro ao salvar o perfil: " + e.getMessage());
            System.out.println("O peso anterior foi mantido.");
        }
    }

    private void menuAtividades() {
        int opcao;

        do {
            System.out.println("\n========== ATIVIDADES E HÁBITOS ==========");
            System.out.println("1 - Cadastrar atividade");
            System.out.println("2 - Listar atividades");
            System.out.println("3 - Concluir atividade");
            System.out.println("4 - Reabrir atividade concluída");
            System.out.println("5 - Remover atividade");
            System.out.println("6 - Consultar detalhes");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro();
            switch (opcao) {
                case 1 -> cadastrarAtividade();
                case 2 -> listarAtividades();
                case 3 -> alterarConclusaoAtividade(true);
                case 4 -> alterarConclusaoAtividade(false);
                case 5 -> removerAtividade();
                case 6 -> consultarAtividade();
                case 0 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarAtividade() {
        System.out.println("\n========== CADASTRAR ATIVIDADE ==========");
        System.out.println("1 - Atividade genérica");
        System.out.println("2 - Aeróbica");
        System.out.println("3 - Arte marcial");
        System.out.println("4 - Calistenia");
        System.out.println("5 - Musculação");
        System.out.println("6 - Lazer / tempo livre");
        System.out.println("7 - Outras metas");
        System.out.println("8 - Projeto");
        System.out.println("9 - Atividade física genérica");
        System.out.println("10 - Atividade extra genérica");
        System.out.println("0 - Cancelar");
        System.out.print("Tipo: ");

        int tipo = lerInteiro();
        if (tipo == 0) {
            System.out.println("Cadastro cancelado.");
            return;
        }
        if (tipo < 1 || tipo > 10) {
            System.out.println("Tipo inválido.");
            return;
        }

        String nome = lerTextoObrigatorio("Nome: ");
        String descricao = lerTextoOpcional("Descrição (opcional): ");
        Tempo tempo = lerTempoAtividade();
        Atividade atividade = criarAtividade(tipo, nome, tempo);
        atividade.setDescricao(descricao);

        adicionarAtividade(atividade);
        if (salvarAtividades()) {
            System.out.println("Atividade cadastrada. UUID: " + atividade.getId());
        } else {
            removerAtividadeDaMemoria(atividade.getId());
            System.out.println("Não foi possível salvar. O cadastro foi desfeito.");
        }
    }

    private Atividade criarAtividade(int tipo, String nome, Tempo tempo) {
        return switch (tipo) {
            case 1 -> new Atividade(nome, tempo);
            case 2 -> {
                Aerobica atividade = new Aerobica(nome, tempo, 300, 3);
                atividade.setFcMedia(120);
                atividade.setDificuldadeBaseFcardMedia();
                yield atividade;
            }
            case 3 -> new ArteMarcial(nome, tempo, 400, 3,
                    new Local("Local não informado", 0, 0));
            case 4 -> {
                Calistenia atividade = new Calistenia(nome, tempo, 250, 3);
                atividade.setSeries(3);
                atividade.setRepeticoes(10);
                yield atividade;
            }
            case 5 -> {
                Musculacao atividade = new Musculacao(nome, tempo, 350, 3,
                        new Local("Academia não informada", 0, 0));
                atividade.setSeries(3);
                atividade.setRepeticoes(10);
                yield atividade;
            }
            case 6 -> {
                LazerTempoLivre atividade = new LazerTempoLivre(nome, tempo);
                atividade.setPrazo("Não definido");
                atividade.setCustoExtra(0);
                yield atividade;
            }
            case 7 -> {
                OutrasMetas atividade = new OutrasMetas(nome, tempo);
                atividade.setPrazo("Não definido");
                atividade.setBeneficios("A definir");
                atividade.setProgressoTotal("0%");
                yield atividade;
            }
            case 8 -> {
                Projeto atividade = new Projeto(nome, tempo);
                atividade.setPrazo("Não definido");
                atividade.setNumeroDePessoas(1);
                atividade.setConcluido("");
                atividade.setFaltante("");
                yield atividade;
            }
            case 9 -> {
                AtividadeFisica atividade = new AtividadeFisica(nome, tempo, 300, 3);
                atividade.calcularDificuldade();
                yield atividade;
            }
            case 10 -> {
                AtividadeExtra atividade = new AtividadeExtra(nome, tempo);
                atividade.setPrazo("Não definido");
                yield atividade;
            }
            default -> throw new IllegalArgumentException("Tipo de atividade inválido.");
        };
    }

    private Tempo lerTempoAtividade() {
        String dia = lerTextoObrigatorio("Dia da semana: ");
        double inicio;
        do {
            inicio = lerDouble("Horário de início (0 a 23,99): ", 0);
            if (inicio >= 24) {
                System.out.println("O horário de início deve ser menor que 24.");
            }
        } while (inicio >= 24);

        while (true) {
            double duracao = lerDouble("Duração em minutos: ", 0.01);
            Tempo tempo = new Tempo(dia, inicio);
            try {
                tempo.setFimBaseMinutos(duracao);
                return tempo;
            } catch (IllegalArgumentException e) {
                System.out.println("Duração inválida: " + e.getMessage());
            }
        }
    }

    private void listarAtividades() {
        List<Atividade> atividades = atividadesAtuais();
        if (atividades.isEmpty()) {
            System.out.println("\nNenhuma atividade cadastrada.");
            return;
        }

        System.out.println("\n========== ATIVIDADES ==========");
        for (Atividade atividade : atividades) {
            String estado = atividade.isCumprida() ? "Concluída" : "Pendente";
            System.out.printf("%s | %s | %s | %s%n",
                    atividade.getId(), atividade.getTipo(), estado, atividade.getNome());
        }
    }

    private void alterarConclusaoAtividade(boolean concluir) {
        Optional<Atividade> encontrada = solicitarAtividadePorId();
        if (encontrada.isEmpty()) {
            return;
        }

        Atividade atividade = encontrada.get();
        boolean estadoAnterior = atividade.isCumprida();
        if (concluir) {
            atividade.concluir();
        } else {
            atividade.reabrir();
        }

        if (salvarAtividades()) {
            System.out.println(concluir ? "Atividade concluída." : "Atividade reaberta.");
        } else {
            atividade.setCumprida(estadoAnterior);
            System.out.println("Não foi possível salvar. O estado anterior foi restaurado.");
        }
    }

    private void removerAtividade() {
        Optional<Atividade> encontrada = solicitarAtividadePorId();
        if (encontrada.isEmpty()) {
            return;
        }

        Atividade atividade = encontrada.get();
        removerAtividadeDaMemoria(atividade.getId());
        if (salvarAtividades()) {
            System.out.println("Atividade removida.");
        } else {
            adicionarAtividade(atividade);
            System.out.println("Não foi possível salvar. A atividade foi restaurada.");
        }
    }

    private void consultarAtividade() {
        Optional<Atividade> encontrada = solicitarAtividadePorId();
        encontrada.ifPresent(this::exibirDetalhesAtividade);
    }

    private Optional<Atividade> solicitarAtividadePorId() {
        if (atividadesAtuais().isEmpty()) {
            System.out.println("\nNenhuma atividade cadastrada.");
            return Optional.empty();
        }

        listarAtividades();
        System.out.print("Informe o UUID da atividade: ");
        String entrada = scanner.nextLine().trim();
        try {
            UUID id = UUID.fromString(entrada);
            Optional<Atividade> atividade = buscarAtividade(id);
            if (atividade.isEmpty()) {
                System.out.println("Atividade não encontrada.");
            }
            return atividade;
        } catch (IllegalArgumentException e) {
            System.out.println("UUID inválido.");
            return Optional.empty();
        }
    }

    private void exibirDetalhesAtividade(Atividade atividade) {
        System.out.println("\n========== DETALHES ==========");
        System.out.println("UUID: " + atividade.getId());
        System.out.println("Nome: " + atividade.getNome());
        System.out.println("Tipo: " + atividade.getTipo());
        System.out.println("Descrição: " + atividade.getDescricao());
        System.out.println("Nível: " + atividade.getNivel());
        System.out.println("Estado: " + (atividade.isCumprida() ? "Concluída" : "Pendente"));
        exibirTempo(atividade.getTempoReservado());

        if (atividade instanceof Aerobica aerobica) {
            System.out.println("Frequência cardíaca média: " + aerobica.getFcMedia());
        }
        if (atividade instanceof ArteMarcial arteMarcial) {
            exibirLocal("Dojo", arteMarcial.getDojo());
        }
        if (atividade instanceof Calistenia calistenia) {
            System.out.println("Séries: " + calistenia.getSeries());
            System.out.println("Repetições: " + calistenia.getRepeticoes());
        }
        if (atividade instanceof Musculacao musculacao) {
            exibirLocal("Academia", musculacao.getAcademia());
            System.out.println("Séries: " + musculacao.getSeries());
            System.out.println("Repetições: " + musculacao.getRepeticoes());
        }
        if (atividade instanceof atividades.AtividadeFisica fisica) {
            System.out.println("Gasto estimado: " + fisica.getKcalPorHora() + " kcal/h");
            System.out.println("Prioridade: " + fisica.getPrioridade());
            System.out.println("Feedback: " + fisica.getFeedback());
        }
        if (atividade instanceof atividades.AtividadeExtra extra) {
            System.out.println("Prazo: " + extra.getPrazo());
        }
        if (atividade instanceof LazerTempoLivre lazer) {
            System.out.println("Custo extra: R$ " + lazer.getCustoExtra());
        }
        if (atividade instanceof OutrasMetas meta) {
            System.out.println("Benefícios: " + meta.getBeneficios());
            System.out.println("Progresso: " + meta.getProgressoTotal());
        }
        if (atividade instanceof Projeto projeto) {
            System.out.println("Pessoas: " + projeto.getNumeroDePessoas());
            System.out.println("Concluído: " + projeto.getConcluido());
            System.out.println("Faltante: " + projeto.getFaltante());
        }
    }

    private void exibirTempo(Tempo tempo) {
        if (tempo == null) {
            System.out.println("Horário: não informado");
            return;
        }
        System.out.println("Dia: " + tempo.getDia());
        System.out.println("Início: " + tempo.getInicioHora());
        System.out.println("Fim: " + tempo.getFimHora());
        System.out.println("Duração: " + tempo.getMinutos() + " minutos");
    }

    private void exibirLocal(String rotulo, Local local) {
        if (local == null) {
            System.out.println(rotulo + ": não informado");
            return;
        }
        System.out.println(rotulo + ": " + local.getNome() + " ("
                + local.getLatitude() + ", " + local.getLongitude() + ")");
    }

    private String lerTextoObrigatorio(String mensagem) {
        String texto;
        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();
            if (texto.isBlank()) {
                System.out.println("Este campo não pode ficar vazio.");
            }
        } while (texto.isBlank());
        return texto;
    }

    private String lerTextoOpcional(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private List<Atividade> atividadesAtuais() {
        return usuario == null ? List.copyOf(atividadesSemPersonagem) : usuario.listarAtividades();
    }

    private Optional<Atividade> buscarAtividade(UUID id) {
        if (usuario != null) {
            return usuario.buscarAtividadePorId(id);
        }
        return atividadesSemPersonagem.stream()
                .filter(atividade -> atividade.getId().equals(id))
                .findFirst();
    }

    private void adicionarAtividade(Atividade atividade) {
        if (usuario == null) {
            atividadesSemPersonagem.add(atividade);
        } else {
            usuario.adicionarAtividade(atividade);
        }
    }

    private void removerAtividadeDaMemoria(UUID id) {
        if (usuario == null) {
            atividadesSemPersonagem.removeIf(atividade -> atividade.getId().equals(id));
        } else {
            usuario.removerAtividade(id);
        }
    }

    private boolean salvarAtividades() {
        try {
            persistenciaAtividade.salvar(atividadesAtuais());
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao salvar atividades: " + e.getMessage());
            return false;
        }
    }

    
    private void cadastrarPersonagem() {
        System.out.println("\n========== CADASTRO ==========");
        System.out.println("Digite 0 no campo nome para cancelar.");

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        if (nome.equals("0")) {
            System.out.println("Cadastro cancelado.");
            return;
        }

        while (nome.isBlank()) {
            System.out.print("Nome não pode ficar vazio. Digite novamente: ");
            nome = scanner.nextLine().trim();

            if (nome.equals("0")) {
                System.out.println("Cadastro cancelado.");
                return;
            }
        }

        double renda = lerDouble("Renda mensal (R$): ", 0);
        double massa = lerDouble("Peso (kg): ", 0.01);
        double alturaCm = lerDouble("Altura (cm): ", 1);
        double altura = alturaCm / 100.0;
        int idade = lerInteiroPositivo("Idade: ");

        char sexo;

        do {
            System.out.print("Sexo (M/F): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            sexo = entrada.length() == 1 ? entrada.charAt(0) : ' ';

            if (sexo != 'M' && sexo != 'F') {
                System.out.println("Informe M ou F.");
            }
        } while (sexo != 'M' && sexo != 'F');

        // Cria o novo personagem sem alterar o atual.
        Usuario novoUsuario = new Usuario(
                nome, renda, massa, altura, idade, sexo
        );
        novoUsuario.setAtividades(new ArrayList<>(atividadesAtuais()));

        try {
            persistencia.salvar(novoUsuario);

            // Só atualiza a referência após salvar com sucesso.
            usuario = novoUsuario;

            System.out.println("\nPersonagem salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar personagem: " + e.getMessage());
            System.out.println("O personagem anterior foi mantido.");
        }
    }

    private void visualizarPersonagem() {
        if (usuario == null) {
            System.out.println("\nNenhum personagem cadastrado.");
            return;
        }

        System.out.println();
        usuario.printers();
    }

    private int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int lerInteiroPositivo(String mensagem) {
        int valor;

        do {
            System.out.print(mensagem);
            valor = lerInteiro();

            if (valor <= 0) {
                System.out.println("Informe um número inteiro positivo.");
            }
        } while (valor <= 0);

        return valor;
    }

    private double lerDouble(String mensagem, double minimo) {
        double valor;

        do {
            System.out.print(mensagem);

            try {
                String entrada = scanner.nextLine()
                        .trim()
                        .replace(",", ".");

                valor = Double.parseDouble(entrada);

                if (!Double.isFinite(valor) || valor < minimo) {
                    System.out.println("Valor inválido. Mínimo: " + minimo);
                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }

        } while (true);
    }
}
