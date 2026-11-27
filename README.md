# SIGA — Sistema de Gestão Acadêmica Simplificado

**Projeto Integrador · Técnicas de Programação II (TP2)** — CST em Desenvolvimento de Software Multiplataforma, Fatec de Porto Ferreira.
Autor: [andre09-cod](https://github.com/andre09-cod) · Entrega final de 02/12/2026.

Este repositório é a entrega do Projeto Integrador. Não há apresentação presencial, então tudo o
que explica o sistema está escrito aqui. **Para ver o resultado mais completo rode a `Aula13`**
(comandos na seção 3).

## 1. O que é o sistema

O SIGA é um sistema acadêmico em Java, feito em console, construído de forma incremental ao longo do
semestre. Cada pasta `AulaNN` é um projeto Java independente que aplica um conceito de projeto de
software sobre o mesmo domínio (alunos, turmas, matrículas, mensalidades): encapsulamento e herança,
padrões criacionais, estruturais e comportamentais, e a separação entre regra de negócio e acesso a
dados (DAO).

## 2. Para que serve

Serve para demonstrar, em código executável e documentado, como organizar um sistema de matrícula de
modo que uma regra nova (um desconto, uma reação a uma matrícula, uma origem de dados) entre sem
reescrever o que já funciona. O foco é a qualidade do projeto, não a interface nem o banco de dados.

## 3. Como executar

Pré-requisito: **JDK 17 ou superior** (`java -version` e `javac -version` devem responder).
Os comandos abaixo foram executados em uma cópia limpa do repositório. Entre na pasta indicada
(a partir da raiz do repositório) e rode os dois comandos:

| Pasta | Entrar na pasta | Compilar | Executar |
|---|---|---|---|
| `Aula01/siga-inicial` | `cd Aula01/siga-inicial` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula05` | `cd Aula05` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula06` | `cd Aula06` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula07/siga-dao` | `cd Aula07/siga-dao` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula08/siga-crud-resolvido` | `cd Aula08/siga-crud-resolvido` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula11` | `cd Aula11` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula12` | `cd Aula12` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula13` | `cd Aula13` | `javac -encoding UTF-8 -d out src/siga/*.java` | `java -cp out siga.Main` |
| `Aula10/SIGA-atividade-Estruturais-resolvida/siga` | `cd Aula10/SIGA-atividade-Estruturais-resolvida/siga/src/main/java` | `javac -encoding UTF-8 -sourcepath . -d out siga/Main.java` | `java -cp out siga.Main` |

Exemplo completo (`Aula13`):

```bash
cd Aula13
javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
```

Saída esperada (resumo): com valor-base de R$ 800,00 os quatro perfis pagam 400, 640, 720 e 800,
iguais na matrícula e no boleto; na turma lotada o aviso da coordenação falha, mas auditoria e SMS
ainda executam. O arquivo completo está em `Aula13/saida-execucao.txt`.

> A pasta `out/` é gerada na compilação e não é versionada (`.gitignore`).
> O separador decimal segue o idioma da JVM: em pt-BR a saída mostra `400,00`; o arquivo de saída
> versionado usa ponto.

## 4. O que o sistema já faz

| Pasta | Conceito aplicado | O que demonstra |
|---|---|---|
| `Aula01/siga-inicial` | Encapsulamento, herança, composição | `Aluno` e `Professor` herdam de `Pessoa`; setters validam (média de 0 a 10); `Turma` contém alunos |
| `Aula05` | Simple Factory e Factory Method | Painéis por perfil (aluno, professor, coordenador, secretaria) criados sem `if/else` no login |
| `Aula06` | Abstract Factory, Builder, Singleton | Famílias MySQL/PostgreSQL, consulta montada passo a passo, acesso único a dados (conexões simuladas) |
| `Aula07/siga-dao` | DAO | `ServicoMatricula` roda com `AlunoDAOMemoria` (Map) e `AlunoDAOLista` (List) sem mudar |
| `Aula08/siga-crud-resolvido` | DAO + camada de serviço | CRUD de alunos com validação central e mensagens de erro específicas |
| `Aula10/.../siga` | Adapter e Facade | Alunos do serviço legado (texto `MATRICULA;NOME;MEDIA`) viram objetos do modelo novo; relatório de situação |
| `Aula11` | Decorator e Composite | Relatórios com cabeçalho, numeração e marca d'água empilháveis; grade curricular em árvore (420 h) |
| `Aula12` | Strategy e Observer (versão intermediária) | Corrige a divergência de desconto entre matrícula e boleto; reações isoladas |
| `Aula13` | Strategy e Observer (**versão final**) | Descontos por política única; cinco reações, com falha isolada |

Contratos (Javadoc) estão nas interfaces e nos métodos públicos de serviço: `AlunoDAO` e
`ServicoAluno` (Aula 8), `PoliticaDesconto`, `ObservadorMatricula`, `PublicadorMatricula`,
`FachadaMatricula`, `SelecionadorPoliticaDesconto` e `GeradorBoleto` (Aula 13), `FonteDeAlunos` e
`FachadaMatricula` (Aula 10). Para gerar o HTML, por exemplo na Aula 8:
`javadoc -encoding UTF-8 -d docs-javadoc Aula08/siga-crud-resolvido/src/siga/*.java`.

## 5. O que não está pronto e limitações conhecidas

Estas são as limitações reais do projeto, verificadas no código:

1. **Sem persistência real.** Os DAOs guardam em memória e os dados somem ao encerrar. Na Aula 6 as
   conexões MySQL/PostgreSQL apenas imprimem mensagens; o serviço legado da Aula 10 devolve uma lista fixa.
2. **Sem testes automatizados.** Não há JUnit; a verificação é feita lendo a saída do `Main` de cada pasta.
3. **Sem build único.** Cada `AulaNN` é um projeto separado (sem Maven/Gradle) e o conceito `Aluno`
   existe em seis versões, uma por pasta. `Aula12` e `Aula13` repetem o mesmo exercício; a `Aula13` é a final.
4. **`Aula01` ainda traz a `Matricula` inicial**, com a cadeia de `if` por tipo de desconto; a refatoração
   dela só aparece, em outra forma, nas Aulas 12 e 13. As atividades presentes no repositório são das
   Aulas 1, 5, 6, 7, 8, 10, 11, 12 e 13.
5. **Validação incompleta.** `ServicoAluno` aceita média `NaN` (ela não é menor que 0 nem maior que 10).
   Nas Aulas 12/13, `valorBase` negativo e `aluno` nulo não são validados: o primeiro gera valor
   negativo e o segundo causa `NullPointerException` nas políticas que consultam o aluno.
6. **Dinheiro em `double`**, sujeito a erro de arredondamento; o correto seria `BigDecimal`.
7. **Observer simples.** Falhas só são escritas na tela (sem nova tentativa ou registro), apenas
   `RuntimeException` é capturada e a publicação é síncrona e não segura para threads. As quatro
   reações iniciais ainda são criadas dentro de `FachadaMatricula`.
8. **Contratos de DAO que divergem.** Na Aula 7, `AlunoDAOLista.atualizar` muda a posição do aluno na
   lista e `inserir` substitui em silêncio um aluno de mesma matrícula; na Aula 8 o DAO rejeita duplicidade.
9. **Saída dependente do ambiente.** Decimais seguem o idioma da JVM e, em alguns terminais Windows, os
   acentos só aparecem corretos com UTF-8 (`chcp 65001`).

## 6. Documentação de projeto

- **Diagramas (Mermaid):** [`docs/diagramas.md`](docs/diagramas.md) — três diagramas, cada um com a pergunta de projeto que responde.
- **Decisões de arquitetura (ADRs):**
  - [ADR-001 — DAO como interface injetada no serviço](docs/adr/ADR-001-dao-como-interface.md)
  - [ADR-002 — Strategy para as políticas de desconto](docs/adr/ADR-002-strategy-para-politicas-de-desconto.md)
  - [ADR-003 — Observer com isolamento de falhas](docs/adr/ADR-003-observer-com-isolamento-de-falhas.md)
- **Evidências por atividade:** o `README.md` de cada pasta `AulaNN` e `Aula06/docs/ETAPAS.md`.

## 7. Percurso e evidência de commit

O histórico de commits registra o trabalho aula a aula. O commit que alterou **código e documentação
juntos** (Javadoc de contrato nos arquivos `.java`, correção do `Main` da `Aula01`, README, ADRs e
diagramas) é o `PREENCHER_HASH`, que tocou **28 arquivos**
(conferir com `git show --stat PREENCHER_HASH`).

## 8. Declaração de uso de ferramentas

A documentação desta entrega final (README, ADRs, diagramas e Javadoc) foi redigida com o auxílio do
assistente de IA Claude, da Anthropic, a partir da leitura do código do repositório, e revisada pelo autor,
que responde pelo conteúdo. Os comandos de execução foram executados e conferidos contra as saídas versionadas.
