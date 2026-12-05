# Decisões técnicas

Este arquivo registra decisões confirmadas e propostas. Uma proposta só deve ser tratada como aprovada depois de confirmação da equipe.

## Decisões desta etapa

### D-001 — Pacotes Java nomeados
- **Status:** preparado para adoção nesta etapa; validar no repositório local antes do commit.
- **Decisão:** usar os pacotes `alimentos`, `atividades` e `classesatributos`, todos em minúsculas.
- **Motivo:** alinhar o caminho dos fontes à declaração `package`, explicitar dependências por `import` e seguir a convenção de nomes de pacotes Java.
- **Impacto:** os diretórios atuais dentro de `src/` passam a ter nomes minúsculos; referências entre pacotes recebem imports.

### D-002 — `src/` como raiz de fontes
- **Status:** adotada no snapshot enviado.
- **Decisão:** manter os arquivos Java dentro de `src/`.
- **Motivo:** organização padrão de fontes e configuração simples no VS Code.

### D-003 — Sem framework de build nesta entrega inicial
- **Status:** proposta para o prazo atual.
- **Decisão proposta:** não introduzir Maven ou Gradle até confirmar que são necessários.
- **Motivo:** reduzir mudanças estruturais e tempo de configuração. A compilação pode ser verificada com `javac` enquanto o projeto permanecer sem dependências externas.

### D-004 — CLI antes da interface gráfica
- **Status:** requisito de execução definido pela equipe; implementação pendente.
- **Decisão:** concluir e validar o fluxo principal no terminal antes de desenvolver a interface.
- **Motivo:** garantir que a lógica do sistema funcione independentemente da camada visual.

### D-005 — PDFs como referência acadêmica
- **Status:** adotada como regra de trabalho.
- **Decisão:** conceitos de POO usados para atender às competências do trabalho devem ser justificados pelos PDFs em `Materiais/`.
- **Motivo:** manter a implementação compatível com o conteúdo trabalhado em aula.

## Registro de novas decisões

Para cada decisão nova, registrar: contexto, alternativas consideradas, decisão, justificativa, impacto nos arquivos e responsável pela aprovação.
