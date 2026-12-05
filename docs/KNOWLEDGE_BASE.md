# Base de conhecimento das aulas

## Objetivo e regra de uso

Este arquivo é um índice de consulta dos oito PDFs fornecidos. Os PDFs originais em `Materiais/` são a fonte primária. O índice não substitui a leitura dos slides: antes de aplicar um conceito, o agente deve abrir o PDF indicado, conferir a página e registrar a referência usada na tarefa.

Não afirmar que um conceito foi ensinado sem localizar evidência no material. Se a página não estiver clara ou o assunto não aparecer nos PDFs, marcar como **não confirmado** e perguntar à equipe.

## Catálogo de materiais

| Arquivo | Páginas | Conteúdo identificado | Consulta inicial |
|---|---:|---|---|
| `1. Herança.pdf` | 44 | Superclasses e subclasses, `extends`, sobrescrita, `protected`, construtores e `super`, hierarquias e classe `Object` | pp. 2–17 e 18–42 |
| `2. Polimorfismo.pdf` | 37 | Polimorfismo por herança, comportamento polimórfico, sobrescrita e processamento de objetos por superclasse | pp. 2–11 e 12–36 |
| `3. Classes e métodos abstratos.pdf` | 12 | Classes abstratas, métodos abstratos, classes concretas e implementação das partes ausentes nas subclasses | pp. 2–12 |
| `4. Interfaces.pdf` | 19 | Declaração e implementação de interfaces; contratos de métodos comuns a classes não relacionadas; uso com polimorfismo | pp. 2–19 |
| `5. Exceções e pacotes.pdf` | 24 | Exceções, `try`, `catch`, `throw`, `finally`, exceções próprias e pacotes Java | pp. 2–24 |
| `6. Classes e métodos genéricos.pdf` | 33 | Métodos genéricos, classes genéricas, parâmetros de tipo, pilha genérica, limites e curingas | pp. 2–31 |
| `7. Java collections.pdf` | 26 | Coleções, `ArrayList`, `List`, `LinkedList`, `Map`, `Queue`, `Set`, iteradores e métodos de `Collections` | pp. 2–24 |
| `8. Java reflection.pdf` | 31 | Reflexão, `Class`, `getClass`, `Class.forName`, inspeção de campos, métodos, construtores, modificadores e superclasses | pp. 2–29 |

## Relação entre competências e código existente

| Competência do norteador | Evidência encontrada no código | Material para consulta |
|---|---|---|
| Herança | `Ingrediente extends Alimento`; classes de atividades estendem `Atividade`, `AtividadeFisica` ou `AtividadeExtra` | `1. Herança.pdf` |
| Polimorfismo | Hierarquias de `Alimento` e `Atividade`; sobrescritas de métodos abstratos e `feedbackAtividade` | `2. Polimorfismo.pdf` |
| Classes/métodos abstratos | `Alimento` e `Ingrediente` são abstratas; métodos abstratos de macronutrientes/proporções | `3. Classes e métodos abstratos.pdf` |
| Interfaces | `Feedback`, implementada por `AtividadeFisica` e subclasses | `4. Interfaces.pdf` |
| Exceções e pacotes | `IllegalArgumentException` em validações; pacotes serão organizados nesta etapa | `5. Exceções e pacotes.pdf` |
| Genéricos | Métodos genéricos `addList`, `removeList` e `atualizarList` em `Usuario` | `6. Classes e métodos genéricos.pdf` |
| Java Collections | Uso de `ArrayList` em `Usuario`, `Dieta`, `Receita` e `Ingrediente` | `7. Java collections.pdf` |
| Reflection | Não foi identificada aplicação de Reflection no código atual | `8. Java reflection.pdf` |

## Procedimento obrigatório para implementação

1. Identificar a competência/conceito necessário.
2. Consultar o PDF correspondente e anotar páginas exatas.
3. Resumir em poucas linhas o conceito conforme os slides.
4. Relacionar o conceito à classe/método que será alterado.
5. Implementar apenas após verificar que a solução está respaldada no material ou receber autorização.
6. Registrar no comentário da tarefa a referência `Material, p. X–Y`.

## Limitações conhecidas

- O índice acima é um mapa de consulta inicial, não uma transcrição integral dos PDFs.
- Princípios SOLID aparecem no norteador como competência exigida, mas não há um PDF específico de SOLID entre os oito arquivos enviados. O conteúdo deve ser confirmado com a equipe/professor antes de tratá-lo como matéria detalhada das aulas.
- Persistência, interface gráfica e arquitetura de CLI não são detalhadas como competências nos PDFs listados; tratar decisões de implementação dessas partes separadamente do conteúdo de POO.
