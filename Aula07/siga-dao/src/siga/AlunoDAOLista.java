package siga; // Define que a classe pertence ao pacote siga.

import java.util.ArrayList; // Permite criar uma lista de alunos.
import java.util.List; // Interface utilizada para representar a lista.

 // Segunda implementação do DAO, usando uma List em memória.
public class AlunoDAOLista implements AlunoDAO {

    // Cria a lista que armazenará os objetos Aluno.
    private final List<Aluno> alunos = new ArrayList<>();

    // Implementa a operação de inserção definida em AlunoDAO.
    @Override
    public void inserir(Aluno aluno) {
        // Remove primeiro um possível aluno com a mesma matrícula.
        remover(aluno.getMatricula());
        // Adiciona o aluno recebido ao final da lista.
        alunos.add(aluno);
    }

    // Implementa a busca por matrícula.
    @Override
    public Aluno buscarPorMatricula(String matricula) {
        // Percorre cada aluno existente na lista.
        for (Aluno aluno : alunos) {
            // Compara a matrícula do aluno com a matrícula pesquisada.
            if (aluno.getMatricula().equals(matricula)) {
                // Retorna o aluno quando encontra a matrícula.
                return aluno;
            }
        }

        // Retorna null quando nenhum aluno possui a matrícula informada.
        return null;
    }

    // Implementa a operação para listar todos os alunos.
    @Override
    public List<Aluno> listarTodos() {
        // Retorna uma nova lista para não expor diretamente a lista interna.
        return new ArrayList<>(alunos);
    }

    // Implementa a atualização de um aluno.
    @Override
    public void atualizar(Aluno aluno) {
        // Verifica se o aluno existe antes de tentar atualizá-lo.
        if (buscarPorMatricula(aluno.getMatricula()) == null) {
            // Informa que não existe aluno com essa matrícula.
            throw new IllegalArgumentException("Aluno não encontrado: " + aluno.getMatricula());
        }

        // Reutiliza a operação inserir para substituir o aluno.
        inserir(aluno);
    }

    // Implementa a remoção por matrícula.
    @Override
    public void remover(String matricula) {
        // Percorre a lista e remove os alunos cuja matrícula seja igual à informada.
        alunos.removeIf(aluno -> aluno.getMatricula().equals(matricula));
    }
}
