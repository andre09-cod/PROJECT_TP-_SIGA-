package siga;

import java.util.List;

/**
 * Camada de serviço: aplica as regras de negócio dos alunos antes de chamar o {@link AlunoDAO}.
 *
 * <p>É o único lugar que valida dados. Regras: nome e matrícula não podem ser nulos nem em
 * branco, e a média deve estar entre 0 e 10 (inclusive). Todas as falhas de regra são
 * sinalizadas com {@link IllegalArgumentException}, cuja mensagem pode ser exibida ao usuário.</p>
 */
public class ServicoAluno {
    private final AlunoDAO dao;

    /**
     * Cria o serviço sobre um DAO; qualquer implementação de {@link AlunoDAO} serve.
     *
     * @param dao acesso aos dados; não pode ser {@code null} (não é validado:
     *            um {@code null} causa {@link NullPointerException} na primeira operação)
     */
    public ServicoAluno(AlunoDAO dao) {
        this.dao = dao;
    }

    /**
     * Cadastra um aluno novo depois de validá-lo.
     *
     * @param aluno aluno a cadastrar
     * @throws IllegalArgumentException se o aluno for nulo, se o nome ou a matrícula
     *                                  estiverem vazios ou se a média estiver fora de 0 a 10
     * @throws IllegalStateException    se já existir aluno com a mesma matrícula
     */
    public void cadastrar(Aluno aluno) {
        validar(aluno);
        dao.inserir(aluno);
    }

    /**
     * Lista todos os alunos cadastrados.
     *
     * @return nova lista, vazia se não houver alunos; alterá-la não afeta os dados
     */
    public List<Aluno> listar() {
        return dao.listarTodos();
    }

    /**
     * Consulta um aluno pela matrícula.
     *
     * @param matricula matrícula do aluno
     * @return o aluno encontrado; nunca {@code null}
     * @throws IllegalArgumentException se não houver aluno com essa matrícula
     *                                  (inclusive quando {@code matricula} é {@code null})
     */
    public Aluno consultar(String matricula) {
        Aluno aluno = dao.buscarPorMatricula(matricula);
        if (aluno == null) {
            throw new IllegalArgumentException(
                    "Aluno não encontrado para a matrícula " + matricula + ".");
        }
        return aluno;
    }

    /**
     * Altera os dados de um aluno já cadastrado; a matrícula identifica quem será alterado.
     *
     * @param aluno novos dados, com a matrícula de um aluno existente
     * @throws IllegalArgumentException se os dados forem inválidos (mesmas regras de
     *                                  {@link #cadastrar(Aluno)}) ou se a matrícula não existir
     */
    public void alterar(Aluno aluno) {
        validar(aluno);
        // Confirma a existência antes de solicitar a atualização.
        consultar(aluno.getMatricula());
        dao.atualizar(aluno);
    }

    /**
     * Exclui o aluno com a matrícula informada.
     *
     * @param matricula matrícula do aluno a excluir
     * @throws IllegalArgumentException se não houver aluno com essa matrícula
     */
    public void excluir(String matricula) {
        // Confirma a existência e deixa o DAO efetuar a remoção.
        consultar(matricula);
        dao.remover(matricula);
    }

    /** Regra de domínio centralizada: é o único lugar que valida os dados. */
    private void validar(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (aluno.getNome() == null || aluno.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (aluno.getMatricula() == null || aluno.getMatricula().isBlank()) {
            throw new IllegalArgumentException("Matrícula é obrigatória.");
        }
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            throw new IllegalArgumentException("Média deve estar entre 0 e 10.");
        }
    }
}
