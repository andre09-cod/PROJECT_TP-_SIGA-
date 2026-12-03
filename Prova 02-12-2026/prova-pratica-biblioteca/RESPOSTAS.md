# Etapa 1 — Diagnóstico

## Problema 1 — a conversão do acervo central

**Em que consiste o problema, e o que acontece quando o sistema cresce:**
O acervo central (`AcervoLegadoWS`) devolve os exemplares como uma matriz de
texto (`{codigo, descricao, situacao}`), com a situação em letra ("D"/"B"), às
vezes em minúscula. A conversão dessa matriz para `Exemplar` foi escrita duas
vezes, uma em `CatalogoExemplares` (`"D".equals(...)`, só maiúscula) e outra em
`RelatorioColecao` (`"D".equalsIgnoreCase(...)`). As cópias já divergem: o
TOM-2003 (situação "d") aparece indisponível no catálogo e disponível no
relatório. Quando o sistema cresce, cada novo consumidor do acervo ganha mais uma
cópia da conversão; qualquer correção ou mudança de formato precisa ser repetida
em todas, e esquecer uma delas gera inconsistências como esta.

**Princípio SOLID violado:**
SRP (Responsabilidade Única): `CatalogoExemplares` e `RelatorioColecao` têm,
além da sua função (listar disponíveis / imprimir relatório), a responsabilidade
de interpretar o formato do serviço externo, por isso mudam por dois motivos.
Também há violação do DIP (Inversão de Dependência), descrita no último campo.

**Classes afetadas (pelo nome):**
`CatalogoExemplares` e `RelatorioColecao` (as duas contêm a conversão e dependem
do serviço). `AcervoLegadoWS` é a origem do formato incompatível, mas não pode ser
alterada.

**Que outra dependência indevida essas classes têm em relação ao
acervo central, e por que ela é um problema:**
As duas recebem e guardam a classe concreta `AcervoLegadoWS` (campo e construtor)
e conhecem o formato bruto dela (posições 0, 1 e 2 da matriz e os códigos "D"/"B").
Isso viola o DIP: classes de alto nível do sistema dependem de um detalhe de baixo
nível, mantido por outra equipe e fora do nosso controle. Se o serviço mudar de
formato ou for substituído, é preciso alterar as duas classes de negócio; e não é
possível trocá-lo por uma implementação alternativa (por exemplo, um dublê em
testes) sem mexer nelas.

## Problema 2 — o ciclo de vida de Emprestimo

**Em que consiste o problema, e o que acontece quando o sistema cresce:**
O ciclo de vida (RESERVADO, EMPRESTADO, ENCERRADO) é controlado por um campo
`String situacao` e por condicionais (`if`/`else`) espalhadas pelos métodos
públicos `emprestar()`, `restituir()` e `anular()`. As regras de transição não
estão em um único lugar, então ninguém lê o ciclo inteiro de uma vez. Para
acrescentar uma fase nova (por exemplo, ATRASADO ou RENOVADO) é preciso alterar
todos os métodos e acrescentar mais condicionais, com risco de esquecer um caso
ou de um erro de digitação na `String` só aparecer em execução.

**Princípio SOLID violado:**
OCP (Aberto/Fechado): incluir uma fase obriga a modificar os métodos já existentes
de `Emprestimo`, em vez de apenas estender o código. Também há violação do SRP,
pois `Emprestimo` mistura os dados do empréstimo (leitor, exemplar) com a lógica
de todas as fases.

**Classes afetadas (pelo nome):**
`Emprestimo`.

---

# Etapa 4 — Justificativa

## Padrão aplicado ao Problema 1

**O problema que ele resolve (descreva antes de nomear o padrão):**
Existe uma interface incompatível (a matriz de texto com situação em letra do
serviço legado, que não pode ser alterado) e vários clientes que precisam dos
dados no formato do próprio sistema (`Exemplar`). O padrão resolve isso colocando
entre os clientes e o serviço uma classe intermediária que implementa a interface
que os clientes esperam (`FonteExemplares`) e traduz o formato legado em um único
lugar (`AcervoLegadoAdapter`, que trata maiúscula e minúscula). Assim a conversão
deixa de ser duplicada e `CatalogoExemplares` e `RelatorioColecao` passam a
depender de uma abstração, sem referenciar a classe concreta do serviço.

**Nome do padrão:**
Adapter (Adaptador).

**Alternativa descartada e por que ela não resolveria por completo:**
Alterar o serviço legado para já devolver `Exemplar` (ou uma situação normalizada).
Isso é inviável porque o serviço é mantido por outra equipe e o sistema não pode
modificá-lo; e, mesmo que fosse possível, criaria acoplamento entre as duas
equipes e as classes consumidoras continuariam dependendo da classe concreta do
serviço. O Adapter isola a conversão do nosso lado, sem tocar no legado.

## Padrão aplicado ao Problema 2

**O problema que ele resolve (descreva antes de nomear o padrão):**
O comportamento de um objeto muda conforme a fase em que ele se encontra, e essa
variação estava codificada em condicionais sobre um campo de texto, espalhadas
por vários métodos. O padrão resolve isso transformando cada fase em uma classe
própria (`Reservado`, `Emprestado`, `Encerrado`) que sabe quais operações são
permitidas nela e para qual fase se vai a partir dela. `Emprestimo` apenas delega
cada chamada à fase atual (uma linha, sem `if`), e o ciclo de vida inteiro pode ser
lido abrindo as classes de fase.

**Nome do padrão:**
State (Estado).

**Alternativa descartada e por que ela não resolveria por completo:**
Trocar a `String` por um `enum`. Isso elimina o erro de digitação e dá tipagem à
situação, mas as condicionais (`if`/`switch`) sobre o enum continuariam espalhadas
pelos três métodos públicos de `Emprestimo`. Para acrescentar uma fase ainda seria
preciso modificar todos esses métodos (violando o OCP), e as regras de transição
continuariam dispersas em vez de agrupadas por fase.
