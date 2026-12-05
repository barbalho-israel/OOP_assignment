package persistencia;

import atividades.Aerobica;
import atividades.ArteMarcial;
import atividades.Atividade;
import atividades.Calistenia;
import atividades.LazerTempoLivre;
import atividades.Musculacao;
import atividades.OutrasMetas;
import atividades.Projeto;
import classesatributos.Local;
import classesatributos.Tempo;

import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/** Persiste atividades sem serializar o agregado {@code Usuario}. */
public class PersistenciaAtividade {

    private static final long LIMITE_BYTES = 10_000_000L;
    private static final long LIMITE_REFERENCIAS = 10_000L;
    private static final long LIMITE_PROFUNDIDADE = 20L;
    private static final long LIMITE_ARRAY = 10_000L;
    private static final int LIMITE_ATIVIDADES = 1_000;

    private static final Set<Class<?>> TIPOS_ATIVIDADE = Set.of(
            Atividade.class,
            atividades.AtividadeFisica.class,
            atividades.AtividadeExtra.class,
            Aerobica.class,
            ArteMarcial.class,
            Calistenia.class,
            Musculacao.class,
            LazerTempoLivre.class,
            OutrasMetas.class,
            Projeto.class
    );

    private static final Set<Class<?>> TIPOS_SERIALIZAVEIS = Set.of(
            ArrayList.class,
            String.class,
            UUID.class,
            Atividade.class,
            atividades.AtividadeFisica.class,
            atividades.AtividadeExtra.class,
            Aerobica.class,
            ArteMarcial.class,
            Calistenia.class,
            Musculacao.class,
            LazerTempoLivre.class,
            OutrasMetas.class,
            Projeto.class,
            Tempo.class,
            Local.class,
            Object[].class
    );

    private static final ObjectInputFilter FILTRO_ATIVIDADES = info -> {
        if (info.depth() > LIMITE_PROFUNDIDADE
                || info.references() > LIMITE_REFERENCIAS
                || info.streamBytes() > LIMITE_BYTES
                || info.arrayLength() > LIMITE_ARRAY) {
            return ObjectInputFilter.Status.REJECTED;
        }

        Class<?> tipo = info.serialClass();
        if (tipo == null) {
            return ObjectInputFilter.Status.UNDECIDED;
        }

        return TIPOS_SERIALIZAVEIS.contains(tipo)
                ? ObjectInputFilter.Status.ALLOWED
                : ObjectInputFilter.Status.REJECTED;
    };

    private final Path arquivo;

    /** Usa o caminho padrão de produção: {@code dados/atividades.dat}. */
    public PersistenciaAtividade() {
        this(Path.of("dados", "atividades.dat"));
    }

    /** Permite indicar outro destino, por exemplo um arquivo temporário de teste. */
    public PersistenciaAtividade(Path arquivo) {
        this.arquivo = Objects.requireNonNull(arquivo, "O caminho do arquivo não pode ser null.")
                .toAbsolutePath()
                .normalize();
    }

    /** Salva uma cópia validada da coleção e substitui o arquivo somente após gravá-la. */
    public void salvar(Collection<? extends Atividade> atividades) throws IOException {
        if (atividades == null) {
            throw new IllegalArgumentException("A coleção de atividades não pode ser null.");
        }
        if (atividades.size() > LIMITE_ATIVIDADES) {
            throw new IOException("A coleção excede o limite de atividades permitido.");
        }

        ArrayList<Atividade> snapshot = new ArrayList<>(atividades.size());
        for (Atividade atividade : atividades) {
            if (atividade == null) {
                throw new IllegalArgumentException("A coleção não pode conter atividade null.");
            }
            if (!TIPOS_ATIVIDADE.contains(atividade.getClass())) {
                throw new InvalidClassException(
                        atividade.getClass().getName(), "Tipo de atividade não permitido.");
            }
            snapshot.add(atividade);
        }

        Path diretorio = arquivo.getParent();
        Files.createDirectories(diretorio);
        Path temporario = Files.createTempFile(
                diretorio, "." + arquivo.getFileName() + ".", ".tmp");

        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    Files.newOutputStream(temporario))) {
                output.writeObject(snapshot);
            }

            if (Files.size(temporario) > LIMITE_BYTES) {
                throw new IOException("A coleção excede o tamanho máximo de arquivo permitido.");
            }

            try {
                Files.move(temporario, arquivo,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    /** Carrega atividades; arquivo ausente significa coleção vazia. */
    public List<Atividade> carregar() throws IOException {
        if (!Files.exists(arquivo) || Files.size(arquivo) == 0) {
            return List.of();
        }

        Object objeto;
        try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(arquivo))) {
            input.setObjectInputFilter(FILTRO_ATIVIDADES);
            objeto = input.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Classe de atividade incompatível com esta versão.", e);
        }

        if (objeto == null || objeto.getClass() != ArrayList.class) {
            throw new InvalidObjectException("O arquivo não contém uma lista de atividades válida.");
        }

        ArrayList<?> lista = (ArrayList<?>) objeto;
        if (lista.size() > LIMITE_ATIVIDADES) {
            throw new InvalidObjectException("O arquivo excede o limite de atividades.");
        }

        ArrayList<Atividade> atividades = new ArrayList<>(lista.size());
        for (Object item : lista) {
            if (!(item instanceof Atividade atividade)
                    || !TIPOS_ATIVIDADE.contains(atividade.getClass())
                    || atividade.getId() == null) {
                throw new InvalidObjectException("O arquivo contém atividade inválida.");
            }
            atividades.add(atividade);
        }

        return List.copyOf(atividades);
    }
}
