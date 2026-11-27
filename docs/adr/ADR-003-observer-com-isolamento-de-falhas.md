# ADR-003 — Observer com isolamento de falhas para as reações à matrícula

- **Status:** aceita
- **Aulas:** 12 (`Aula12`) e 13 (`Aula13`)

## Contexto

Depois de registrar uma matrícula, a fachada executava em sequência quatro reações: e-mail,
painel de vagas, aviso da coordenação (só se a turma estivesse lotada) e auditoria. A
fachada conhecia todas elas e, no código original, se uma lançasse exceção, **as reações
seguintes não rodavam**; com a turma lotada a falha do aviso impedia a auditoria.

## Decisão

Criar `ObservadorMatricula` (`atualizar(EventoMatricula)`) e o `PublicadorMatricula`, que
guarda a lista de observadores e chama cada um dentro de um `try/catch` de
`RuntimeException`, registrando o erro e seguindo para o próximo. A matrícula é gravada
**antes** de publicar o evento, então uma reação com defeito não desfaz o cadastro. A
condição "turma lotada" saiu da fachada e passou para `AvisoCoordenacao`. Reações novas
entram por `FachadaMatricula.adicionarObservador`; a quinta reação (`NotificadorSms`) foi
acrescentada com uma linha no `Main`, sem alterar a fachada.

## Alternativa descartada

**Manter a fachada chamando cada reação diretamente, uma após a outra, e proteger com um
`try/catch` em volta de cada chamada dentro da própria fachada.** Isolaria as falhas, mas
a fachada continuaria conhecendo todas as reações e precisaria ser editada a cada reação
nova (por exemplo, o SMS), além de continuar com a condição de turma lotada misturada à
orquestração.

## Consequências

- **Bom:** na saída de `Aula13`, em turma lotada o aviso falha de propósito e auditoria e SMS
  continuam sendo executados.
- **Bom:** cada reação é testável e substituível isoladamente.
- **Custo:** as quatro reações iniciais ainda são instanciadas no construtor de
  `FachadaMatricula`; só as reações adicionais dispensam alterar a fachada.
- **Custo:** a falha é apenas escrita na saída padrão; não há nova tentativa nem registro
  persistente. Só `RuntimeException` é capturada (um `Error` interrompe a publicação).
- **Limite atual:** a publicação é síncrona e não é segura para uso concorrente.
