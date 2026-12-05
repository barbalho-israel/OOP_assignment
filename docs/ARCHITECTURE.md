# Arquitetura atual

## Visão geral

O repositório contém o início de uma aplicação acadêmica Java de acompanhamento de desenvolvimento pessoal, saúde, alimentação e atividades. O código existente está organizado em três pacotes de domínio. Esta documentação descreve somente o que foi encontrado no código-fonte atual; não significa que todas as funcionalidades do norteador estejam implementadas.

## Organização dos fontes

```text
src/
├── alimentos/          # Alimentos, ingredientes, receitas e dieta
├── atividades/         # Atividades, atividades físicas e feedback
└── classesatributos/   # Usuário, tempo, local e saúde
```

## Pacote `alimentos`

- `Alimento`: classe abstrata base com nome, calorias, massa, custo médio e descrição. Declara operações abstratas para proporções e macronutrientes.
- `Ingrediente`: classe abstrata que estende `Alimento`; mantém quantidades de proteínas, carboidratos e gorduras, fonte e mercados (`ArrayList<Local>`).
- `Carbo`, `Gordura` e `Proteina`: especializações de `Ingrediente`.
- `Receita`: estende `Alimento`, agrega ingredientes e possui um `Tempo` de preparo.
- `Dieta`: mantém uma lista de `Alimento` e permite adicionar/remover receitas e calcular macros restantes.

Dependências externas ao pacote: `classesatributos.Local` e `classesatributos.Tempo`.

## Pacote `atividades`

- `Atividade`: classe-base com nome, descrição, tipo, nível, prazo temporal e estado de conclusão.
- `AtividadeExtra`: estende `Atividade` e adiciona prazo.
- `AtividadeFisica`: estende `Atividade`, implementa `Feedback` e mantém gasto calórico, prioridade e feedback.
- `Feedback`: interface com `feedbackAtividade(String)`.
- `Aerobica`, `ArteMarcial`, `Calistenia` e `Musculacao`: especializações de atividade física.
- `LazerTempoLivre`, `OutrasMetas` e `Projeto`: especializações de atividade extra.

Dependências externas ao pacote: `classesatributos.Tempo` e, em `ArteMarcial` e `Musculacao`, `classesatributos.Local`.

## Pacote `classesatributos`

- `Local`: nome e coordenadas geográficas.
- `Tempo`: dia, horário de início, horário de fim e duração em minutos; contém métodos para calcular fim ou duração.
- `Saude`: classe atualmente vazia.
- `Usuario`: armazena dados pessoais, listas de `Atividade` e `Dieta`, calcula IMC, classificação de IMC, percentual de gordura estimado e TMB; também contém métodos genéricos para manipular listas.

Dependências externas ao pacote: `atividades.Atividade` e `alimentos.Dieta`.

## Relacionamentos principais

```text
Alimento (abstrata)
└── Ingrediente (abstrata)
    ├── Carbo
    ├── Gordura
    └── Proteina
└── Receita

Atividade
├── AtividadeExtra
│   ├── LazerTempoLivre
│   ├── OutrasMetas
│   └── Projeto
└── AtividadeFisica (implementa Feedback)
    ├── Aerobica
    ├── ArteMarcial
    ├── Calistenia
    └── Musculacao

Usuario --> ArrayList<Atividade>
Usuario --> ArrayList<Dieta>
Dieta --> ArrayList<Alimento>
Receita --> ArrayList<Ingrediente>
```

## Estado e limites conhecidos

- Não foi encontrada classe com método `public static void main(String[] args)` no código analisado.
- Não há configuração Maven ou Gradle identificada no snapshot.
- A classe `Saude` está vazia.
- O código ainda não implementa, de forma identificável, persistência de perfil, sistema completo de níveis/atributos, hábitos com moedas/vida, monitores ou recomendações completas descritas no norteador.
- A compilação conjunta do snapshot original falhava por chamada a `super(...)` fora da primeira instrução do construtor de `Ingrediente`.
- A refatoração de pacotes proposta mantém os três grupos existentes e explicita suas dependências.

## Interfaces entre camadas

Ainda não existe uma separação formal entre núcleo de domínio, CLI e interface gráfica. A evolução recomendada é manter regras e modelos no domínio e fazer a CLI/interface chamar esses serviços, sem duplicar regras de negócio. Essa separação é uma recomendação futura, não uma estrutura já implementada.
