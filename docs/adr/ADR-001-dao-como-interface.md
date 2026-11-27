# ADR-001 — Acesso a dados por uma interface DAO injetada no serviço

- **Status:** aceita
- **Aulas:** 7 (`Aula07/siga-dao`) e 8 (`Aula08/siga-crud-resolvido`)

## Contexto

O código inicial da Aula 7 (`BancoSimulado`) fazia o serviço de matrícula montar e
executar SQL diretamente. A regra de negócio (por exemplo, "média entre 0 e 10") ficava
misturada com o detalhe de onde e como os alunos são guardados. A mesma classe tinha duas
razões para mudar: uma regra do domínio e uma mudança no armazenamento.

## Decisão

Criar a interface `AlunoDAO` (inserir, buscar por matrícula, listar, atualizar, remover)
e fazer o serviço (`ServicoMatricula`, depois `ServicoAluno`) receber um `AlunoDAO`
**pelo construtor**. O serviço guarda as regras de negócio; as implementações guardam e
recuperam os dados. Hoje existem duas implementações em memória: `AlunoDAOMemoria`
(usa `Map` na Aula 7 e `List` na Aula 8) e `AlunoDAOLista` (Aula 7).

## Alternativa descartada

**Manter o SQL e o armazenamento dentro da classe de serviço** (a situação inicial da
Aula 7). Foi descartada porque obriga a alterar a classe de regras sempre que o
armazenamento muda, impede testar a regra sem o "banco" e viola SRP e DIP: o serviço
dependia de um detalhe concreto, e não de uma abstração.

## Consequências

- **Bom:** na Aula 7 o mesmo `ServicoMatricula` roda com `AlunoDAOMemoria` e com
  `AlunoDAOLista` sem nenhuma alteração; trocar de DAO é trocar o objeto passado ao
  construtor.
- **Bom:** a validação fica em um só lugar (o serviço) e o DAO só cuida de dados.
- **Custo:** as implementações podem divergir em detalhes que o contrato não fixa. Na
  Aula 7, `AlunoDAOLista.atualizar` move o aluno para o fim da lista, enquanto
  `AlunoDAOMemoria` mantém a ordem; e `inserir` substitui em silêncio um aluno de mesma
  matrícula (a duplicidade só é barrada pelo serviço). Na Aula 8 o contrato foi
  endurecido: o DAO rejeita duplicidade com `IllegalStateException`.
- **Custo:** o serviço da Aula 8 confere a existência do aluno e o DAO confere de novo
  (`consultar` seguido de `remover`); a checagem é duplicada e não é atômica.
- **Limite atual:** nenhuma implementação grava em disco ou banco; os dados somem ao
  encerrar o programa.
