# SIGA — Atividade DAO — Código comentado

Este projeto foi deixado com comentários explicando o funcionamento do código de forma simples, como material de estudo.

## O que foi feito

### Etapa 1 — Identificar o problema
A atividade pede identificar SQL misturado com regra de negócio. O problema principal é que a classe de serviço passa a ter duas responsabilidades:
- regra de negócio;
- acesso/persistência dos dados.

Isso viola principalmente **SRP** e **DIP**.

### Etapa 2 — Criar `AlunoDAO`
`AlunoDAO` é uma interface. Ela define as operações que o sistema precisa para trabalhar com alunos:
- inserir;
- buscar por matrícula;
- listar;
- atualizar;
- remover.

A interface não conhece SQL, tabelas ou banco específico.

### Etapa 3 — Criar `AlunoDAOMemoria`
`AlunoDAOMemoria` implementa `AlunoDAO` usando um `Map<String, Aluno>`.
Assim, é possível testar a aplicação sem instalar ou conectar um banco de dados.

### Etapa 4 — Refatorar `ServicoMatricula`
`ServicoMatricula` recebe um `AlunoDAO` pelo construtor:

```java
public ServicoMatricula(AlunoDAO alunoDAO)
```

Dessa forma, a classe depende da abstração e não de uma implementação específica.

### Etapa 5 — Trocar a implementação
O projeto possui duas implementações:
- `AlunoDAOMemoria` → usa `Map`;
- `AlunoDAOLista` → usa `List`.

O `ServicoMatricula` é o mesmo. Só mudamos o objeto enviado ao construtor.

## Como executar

JDK 17 ou superior:

```bash
javac -d bin src/siga/*.java
java -cp bin siga.Main
```

## Arquivos

- `Aluno.java` — entidade Aluno.
- `AlunoDAO.java` — interface/abstração.
- `AlunoDAOMemoria.java` — DAO usando Map.
- `AlunoDAOLista.java` — DAO usando List.
- `ServicoMatricula.java` — regras de negócio.
- `BancoSimulado.java` — simulador usado para representar a situação inicial.
- `Main.java` — executa os testes e demonstra a troca do DAO.

Todos os arquivos `.java` possuem comentários explicando as linhas e os conceitos usados.
