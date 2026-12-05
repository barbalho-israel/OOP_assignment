
package persistencia;

import classesatributos.Usuario;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Properties;

public class PersistenciaUsuario {

    private final Path arquivo = Path.of("dados", "usuario.properties");

    public void salvar(Usuario usuario) throws IOException {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }

        validarDados(
                usuario.getNome(),
                usuario.getRenda(),
                usuario.getMassa(),
                usuario.getAltura(),
                usuario.getIdade(),
                usuario.getSexo()
        );

        Properties propriedades = new Properties();

        propriedades.setProperty("nome", usuario.getNome());
        propriedades.setProperty("renda", String.valueOf(usuario.getRenda()));
        propriedades.setProperty("massa", String.valueOf(usuario.getMassa()));
        propriedades.setProperty("altura", String.valueOf(usuario.getAltura()));
        propriedades.setProperty("idade", String.valueOf(usuario.getIdade()));
        propriedades.setProperty("sexo", String.valueOf(usuario.getSexo()));

        Files.createDirectories(arquivo.getParent());

        try (Writer writer = Files.newBufferedWriter(
                arquivo, StandardCharsets.UTF_8)) {
            propriedades.store(writer, "Dados do personagem");
        }
    }

    public Optional<Usuario> carregar() throws IOException {
        if (!Files.exists(arquivo)) {
            return Optional.empty();
        }

        Properties propriedades = new Properties();

        try (Reader reader = Files.newBufferedReader(
                arquivo, StandardCharsets.UTF_8)) {
            propriedades.load(reader);
        }

        try {
            String nome = propriedades.getProperty("nome");
            double renda = Double.parseDouble(propriedades.getProperty("renda"));
            double massa = Double.parseDouble(propriedades.getProperty("massa"));
            double altura = Double.parseDouble(propriedades.getProperty("altura"));
            int idade = Integer.parseInt(propriedades.getProperty("idade"));
            char sexo = propriedades.getProperty("sexo").charAt(0);

            validarDados(nome, renda, massa, altura, idade, sexo);

            Usuario usuario = new Usuario(
                    nome, renda, massa, altura, idade, sexo
            );

            return Optional.of(usuario);

        } catch (RuntimeException e) {
            throw new IOException("Arquivo de personagem inválido.", e);
        }
    }

    private void validarDados(
            String nome,
            double renda,
            double massa,
            double altura,
            int idade,
            char sexo
    ) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido.");
        }

        if (!Double.isFinite(renda) || renda < 0) {
            throw new IllegalArgumentException("Renda inválida.");
        }

        if (!Double.isFinite(massa) || massa <= 0) {
            throw new IllegalArgumentException("Massa inválida.");
        }

        if (!Double.isFinite(altura) || altura <= 0) {
            throw new IllegalArgumentException("Altura inválida.");
        }

        if (idade <= 0) {
            throw new IllegalArgumentException("Idade inválida.");
        }

        if (sexo != 'M' && sexo != 'F') {
            throw new IllegalArgumentException("Sexo inválido.");
        }
    }
}