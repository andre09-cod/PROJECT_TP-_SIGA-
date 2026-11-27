package siga; // Define que a interface pertence ao pacote siga.

import java.util.List; // Importa List para permitir devolver vários alunos.

 // Esta interface representa a abstração de acesso aos dados de alunos.
public interface AlunoDAO {

    // Define a operação para inserir um aluno.
    void inserir(Aluno aluno);

    // Define a operação para buscar um aluno usando a matrícula.
    Aluno buscarPorMatricula(String matricula);

    // Define a operação para listar todos os alunos.
    List<Aluno> listarTodos();

    // Define a operação para atualizar um aluno existente.
    void atualizar(Aluno aluno);

    // Define a operação para remover um aluno pela matrícula.
    void remover(String matricula);
}
