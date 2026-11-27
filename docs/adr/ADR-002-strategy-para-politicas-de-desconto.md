# ADR-002 — Strategy para as políticas de desconto da matrícula

- **Status:** aceita
- **Aulas:** 12 (`Aula12`, versão intermediária) e 13 (`Aula13`, versão final)

## Contexto

O desconto era calculado por duas cadeias de `if/else` copiadas: uma em
`Matricula.calcularValor` e outra em `GeradorBoleto.calcularValorDoBoleto`. Quando a regra
do egresso (90% do valor) foi criada em `Matricula`, ninguém atualizou a cópia do boleto.
Resultado verificado na Aula 12: para o valor-base de R$ 800,00, a aluna Ana Pereira
(egresso) pagava **R$ 720,00 na matrícula e R$ 800,00 no boleto**.

## Decisão

Extrair a interface `PoliticaDesconto` (`calcular(Aluno, double)`) com uma classe por
regra: `DescontoBolsista` (50%), `DescontoServidor` (20%), `DescontoEgresso` (10%) e
`SemDesconto`. A `Matricula` recebe a política no construtor e o `GeradorBoleto` usa **a
mesma** política. A escolha da política para cada aluno fica somente em
`SelecionadorPoliticaDesconto`, que preserva a prioridade bolsista, servidor, egresso.

## Alternativa descartada

**Corrigir só a cópia do boleto**, acrescentando o ramo do egresso na segunda cadeia de
`if/else`. Resolveria o sintoma, mas manteria duas cópias da mesma regra: o próximo
desconto criado poderia ser esquecido em um dos lugares, e cada perfil novo continuaria
exigindo alterar métodos já testados, o que viola o princípio aberto/fechado.

## Consequências

- **Bom:** cada percentual existe uma única vez; matrícula e boleto não podem mais
  divergir, e a saída de `Aula13` mostra os dois valores iguais para os quatro perfis.
- **Bom:** acrescentar um perfil novo é criar uma classe que implementa `PoliticaDesconto`.
- **Custo:** a cadeia de `if` não desapareceu, ela se concentrou em
  `SelecionadorPoliticaDesconto`, que ainda precisa ser editado para reconhecer um perfil novo.
- **Custo:** os descontos não se acumulam: um aluno bolsista e servidor recebe só os 50%.
- **Limite atual:** valores em dinheiro usam `double`, e `valorBase` e `aluno` nulos não são
  validados (ver "Limitações" no README).
