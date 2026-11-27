package siga.fonte;

import java.util.List;

/**
 * Contrato que o sistema novo espera de qualquer origem de alunos (alvo do Adapter).
 *
 * <p>Quem consome esta interface não sabe se os dados vêm de um serviço legado,
 * de um banco ou de um arquivo.</p>
 */
public interface FonteDeAlunos {

    /**
     * Obtém todos os alunos da origem, já convertidos para o modelo novo.
     *
     * @return lista de alunos, vazia se a origem não tiver registros; nunca {@code null}
     * @throws IllegalArgumentException se algum registro da origem estiver em formato inválido
     *                                  (no adaptador legado: número de campos diferente de 3 ou
     *                                  média que não seja número; {@link NumberFormatException}
     *                                  é subclasse de {@code IllegalArgumentException})
     */
    List<Aluno> listarAlunos();
}
