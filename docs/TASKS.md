# Quadro de tarefas

Legenda: `[ ]` pendente · `[x]` concluída · `[!]` bloqueada/precisa de decisão.

## P0 — estrutura e compilação
- [x] Inspecionar os 22 arquivos Java do snapshot.
- [x] Identificar ausência de declarações `package`.
- [x] Preparar nomes de pacotes `alimentos`, `atividades` e `classesatributos`.
- [x] Mapear imports entre pacotes.
- [x] Identificar erro de `super(...)` em `Ingrediente`.
- [ ] Aplicar a refatoração preparada no repositório local.
- [ ] Compilar no VS Code e pelo terminal.
- [ ] Avaliar o aviso `this-escape` em `Ingrediente.setTipo()`; não corrigir sem avaliar impacto.

## P1 — entendimento do escopo
- [ ] Converter cada item do norteador em critério de aceitação verificável.
- [ ] Identificar o que já está implementado, parcial ou ausente.
- [ ] Definir escopo mínimo de entrega com a equipe.
- [ ] Identificar a classe principal/fluxo de execução; atualmente não foi encontrado método `main`.

## P2 — implementação
- [ ] Criar fluxo principal CLI aprovado.
- [ ] Implementar funcionalidades prioritárias do escopo mínimo.
- [ ] Tratar entradas inválidas e exceções.
- [ ] Criar testes/demonstrações para os fluxos principais.
- [ ] Verificar requisitos de POO do norteador.

## P3 — interface e entrega
- [ ] Definir interface após estabilizar CLI.
- [ ] Integrar interface ao núcleo sem duplicar regras.
- [ ] Atualizar documentação de execução.
- [ ] Fazer revisão final com base no norteador.

## Bloqueios/observações
- O snapshot recebido não contém classe `main` identificável.
- O snapshot não contém configuração Maven/Gradle.
- A classe `Saude` está vazia.
- O PDF específico de SOLID não está entre os oito materiais enviados; confirmar a fonte esperada.
- Não fazer push/merge nem alterar branches sem conferir o estado remoto e obter autorização.
