# SIGA — Aula 1: encapsulamento, herança e composição

**Técnicas de Programação II (TP2)** · CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Esta pasta parte do código inicial da disciplina e traz a refatoração pedida na Aula 1.

## O que está implementado

- `Pessoa`: superclasse com `nome` privado e setter que rejeita nome vazio.
- `Aluno` e `Professor` herdam de `Pessoa`. `Aluno` acrescenta matrícula, média (0 a 10) e situação (ativo); `Professor` acrescenta disciplina.
- Os setters validam o valor: se for inválido, escrevem uma mensagem e mantêm o valor anterior (não lançam exceção).
- `Turma` contém uma lista de `Aluno` (composição).
- `Main` demonstra as médias inválidas (-5 e 15) sendo rejeitadas.

## O que continua como no código inicial

`Matricula.java` ainda tem a cadeia de `if/else` por tipo de desconto (problema de OCP). Ela não foi refatorada nesta pasta; a solução aparece, em outra forma, nas pastas `Aula12` e `Aula13`.

## Como executar

JDK 17 ou superior, a partir desta pasta:

```bash
javac -encoding UTF-8 -d out src/siga/*.java
java -cp out siga.Main
```
