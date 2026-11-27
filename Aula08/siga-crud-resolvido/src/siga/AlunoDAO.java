package siga;

import java.util.List;

/**
 * Contrato de acesso aos dados dos alunos (padrão DAO).
 *
 * <p>A interface não conhece o meio de armazenamento (memória, arquivo, banco) nem regras
 * de negócio como a faixa válida da média; isso é responsabilidade de {@link ServicoAluno}.
 * A chave de identificação de um aluno é a matrícula.</p>
 */
public interface AlunoDAO {

    /**
     * Grava um aluno novo (Create).
     *
     * @param aluno aluno a gravar; não pode ser {@code null}
     * @throws IllegalArgumentException se {@code aluno} for {@code null}
     * @throws IllegalStateException    se já existir aluno com a mesma matrícula
     */
    void inserir(Aluno aluno);

    /**
     * Procura um aluno pela matrícula (Read, um).
     *
     * @param matricula matrícula procurada
     * @return o aluno encontrado ou {@code null} se não houver nenhum com essa matrícula
     */
    Aluno buscarPorMatricula(String matricula);

    /**
     * Lista todos os alunos gravados (Read, todos), na ordem de inserção.
     *
     * @return nova lista (cópia defensiva), vazia se não houver alunos; alterá-la
     *         não afeta o armazenamento
     */
    List<Aluno> listarTodos();

    /**
     * Substitui os dados do aluno que tem a mesma matrícula (Update).
     *
     * @param aluno novos dados; sua matrícula identifica o registro a substituir
     * @throws IllegalArgumentException se {@code aluno} for {@code null} ou se não existir
     *                                  aluno com a matrícula informada
     */
    void atualizar(Aluno aluno);

    /**
     * Apaga o aluno com a matrícula informada (Delete).
     *
     * @param matricula matrícula do aluno a remover
     * @throws IllegalArgumentException se não existir aluno com essa matrícula
     */
    void remover(String matricula);
}
