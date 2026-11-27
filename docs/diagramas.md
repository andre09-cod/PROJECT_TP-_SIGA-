# Diagramas do projeto

Todos os diagramas são Mermaid e renderizam direto no GitHub. Cada um responde a uma pergunta
de projeto escrita logo acima dele.

## 1. Quem decide o desconto de uma matrícula e quem reage a ela? (`Aula13`)

Pergunta de projeto: *se amanhã surgir um novo perfil de desconto ou uma nova reação à matrícula, em
quais classes é preciso mexer?* Resposta visível no diagrama: um novo perfil exige uma nova
implementação de `PoliticaDesconto` e uma edição em `SelecionadorPoliticaDesconto`; uma nova reação
exige somente uma nova implementação de `ObservadorMatricula`, registrada por `adicionarObservador`.

```mermaid
classDiagram
    direction LR
    class PoliticaDesconto {
        <<interface>>
        +calcular(aluno, valorBase) double
    }
    class DescontoBolsista
    class DescontoServidor
    class DescontoEgresso
    class SemDesconto
    PoliticaDesconto <|.. DescontoBolsista
    PoliticaDesconto <|.. DescontoServidor
    PoliticaDesconto <|.. DescontoEgresso
    PoliticaDesconto <|.. SemDesconto

    class SelecionadorPoliticaDesconto {
        +selecionar(aluno) PoliticaDesconto
    }
    class Matricula {
        +calcularValor(valorBase) double
    }
    class GeradorBoleto {
        +emitir(aluno, valorBase, politica)
    }
    SelecionadorPoliticaDesconto ..> PoliticaDesconto : escolhe
    Matricula --> PoliticaDesconto : recebe no construtor
    GeradorBoleto ..> PoliticaDesconto : usa a mesma

    class ObservadorMatricula {
        <<interface>>
        +atualizar(evento) void
    }
    class NotificadorEmail
    class PainelVagas
    class AvisoCoordenacao
    class RegistroAuditoria
    class NotificadorSms
    ObservadorMatricula <|.. NotificadorEmail
    ObservadorMatricula <|.. PainelVagas
    ObservadorMatricula <|.. AvisoCoordenacao
    ObservadorMatricula <|.. RegistroAuditoria
    ObservadorMatricula <|.. NotificadorSms

    class PublicadorMatricula {
        +adicionarObservador(observador)
        +publicar(evento)
    }
    class FachadaMatricula {
        +matricular(aluno, turma, lotada, politica) Matricula
        +adicionarObservador(observador)
    }
    PublicadorMatricula o-- ObservadorMatricula : notifica
    FachadaMatricula --> PublicadorMatricula
    FachadaMatricula ..> Matricula : cria e armazena
    note for FachadaMatricula "Instancia as 4 reações iniciais no construtor; o SMS entra por adicionarObservador"
```

## 2. O que acontece quando uma reação falha numa turma lotada? (`Aula13`)

Pergunta de projeto: *a falha do aviso da coordenação impede a auditoria ou desfaz a matrícula?*
Resposta: não. A matrícula já foi gravada e o publicador captura o erro e segue para o próximo.

```mermaid
sequenceDiagram
    participant Main
    participant Fachada as FachadaMatricula
    participant Pub as PublicadorMatricula
    participant Email as NotificadorEmail
    participant Painel as PainelVagas
    participant Aviso as AvisoCoordenacao
    participant Aud as RegistroAuditoria
    participant Sms as NotificadorSms

    Main->>Fachada: matricular(aluno, "DSM-2B", lotada=true, politica)
    Fachada->>Fachada: grava a matrícula no armazém
    Fachada->>Pub: publicar(evento)
    Pub->>Email: atualizar(evento)
    Pub->>Painel: atualizar(evento)
    Pub->>Aviso: atualizar(evento)
    Aviso--xPub: IllegalStateException (serviço indisponível)
    Note over Pub: captura RuntimeException, escreve [aviso] e continua
    Pub->>Aud: atualizar(evento)
    Pub->>Sms: atualizar(evento)
    Fachada-->>Main: matrícula criada
```

## 3. Em que camada mora cada regra do CRUD de alunos? (`Aula08`)

Pergunta de projeto: *onde fica a validação da média e onde ficam as regras de duplicidade e de
existência?* Resposta: a validação de dados só existe no serviço; duplicidade e existência são
checadas pelo DAO (e a existência também pelo serviço).

```mermaid
flowchart LR
    Main["Main<br/>apresentação: captura exceções e mostra mensagens"]
    Servico["ServicoAluno<br/>regras: nome e matrícula obrigatórios, média de 0 a 10"]
    DAO["AlunoDAO<br/>interface do contrato de dados"]
    Mem["AlunoDAOMemoria<br/>duplicidade, existência, cópia defensiva"]
    Main --> Servico
    Servico --> DAO
    Mem -.->|implementa| DAO
```
