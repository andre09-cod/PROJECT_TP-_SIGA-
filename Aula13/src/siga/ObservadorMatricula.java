package siga;

/**
 * Contrato comum das reações a uma matrícula já registrada (papel Observer).
 *
 * <p>Cada reação (e-mail, painel de vagas, auditoria, SMS...) é uma implementação
 * independente. Para acrescentar uma nova, basta implementar esta interface e
 * registrá-la com {@link FachadaMatricula#adicionarObservador(ObservadorMatricula)}.</p>
 */
public interface ObservadorMatricula {

    /**
     * Reage a uma matrícula recém-registrada.
     *
     * <p>O método é chamado depois que a matrícula já foi gravada, então uma falha aqui
     * não desfaz a matrícula. Exceções não verificadas ({@link RuntimeException}) são
     * capturadas por {@link PublicadorMatricula} e não impedem que os demais
     * observadores sejam notificados.</p>
     *
     * @param evento dados do que aconteceu (matrícula e se a turma está lotada);
     *               nunca é {@code null} quando chamado por {@link PublicadorMatricula}
     *               a partir de {@link FachadaMatricula}
     * @throws RuntimeException se a reação não puder ser concluída; a implementação
     *                          pode lançar à vontade, pois o publicador isola a falha
     */
    void atualizar(EventoMatricula evento);
}
