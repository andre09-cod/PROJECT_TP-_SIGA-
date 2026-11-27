package siga; // Define que a classe pertence ao pacote siga.

import java.util.ArrayList; // Permite criar uma lista a partir dos valores do Map.
import java.util.LinkedHashMap; // Implementação de Map que mantém a ordem de inserção.
import java.util.List; // Representa uma lista de alunos.
import java.util.Map; // Interface usada para trabalhar com chave e valor.

 // Implementação do DAO que guarda os alunos somente na memória.
public class AlunoDAOMemoria implements AlunoDAO {

    // Cria um Map onde a chave é a matrícula e o valor é o objeto Aluno.
    private final Map<String, Aluno> alunos = new LinkedHashMap<>();

    // Implementa a operação de inserção definida na interface.
    @Override
    public void inserir(Aluno aluno) {
        // Usa a matrícula como chave e guarda o aluno no Map.
        alunos.put(aluno.getMatricula(), aluno);
    }

    // Implementa a busca de aluno pela matrícula.
    @Override
    public Aluno buscarPorMatricula(String matricula) {
        // Procura no Map o aluno associado à matrícula recebida.
        return alunos.get(matricula);
    }

    // Implementa a operação que devolve todos os alunos.
    @Override
    public List<Aluno> listarTodos() {
        // Cria uma nova lista contendo os valores armazenados no Map.
        return new ArrayList<>(alunos.values());
    }

    // Implementa a atualização de um aluno.
    @Override
    public void atualizar(Aluno aluno) {
        // Verifica se a matrícula ainda não está cadastrada.
        if (!alunos.containsKey(aluno.getMatricula())) {
            // Interrompe a operação informando que o aluno não foi encontrado.
            throw new IllegalArgumentException("Aluno não encontrado: " + aluno.getMatricula());
        }

        // Substitui o aluno antigo pelo novo objeto usando a mesma matrícula.
        alunos.put(aluno.getMatricula(), aluno);
    }

    // Implementa a remoção de um aluno.
    @Override
    public void remover(String matricula) {
        // Remove do Map o aluno que possui a matrícula informada.
        alunos.remove(matricula);
    }
}
