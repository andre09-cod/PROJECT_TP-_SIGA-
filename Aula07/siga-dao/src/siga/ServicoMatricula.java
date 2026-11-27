package siga; // Define que a classe pertence ao pacote siga.

import java.util.List; // Importa List para trabalhar com vários alunos.

 // Classe responsável pelas regras de negócio relacionadas às matrículas.
public class ServicoMatricula {

    // Guarda uma referência para a abstração AlunoDAO.
    private final AlunoDAO alunoDAO;

    // Construtor que recebe qualquer implementação de AlunoDAO.
    public ServicoMatricula(AlunoDAO alunoDAO) {
        // Armazena o DAO recebido para ser usado pelos métodos da classe.
        this.alunoDAO = alunoDAO;
    }

    // Realiza a matrícula de um aluno.
    public void matricular(Aluno aluno) {
        // Primeiro verifica se a média do aluno é válida.
        validarMedia(aluno);

        // Verifica se já existe outro aluno com a mesma matrícula.
        if (alunoDAO.buscarPorMatricula(aluno.getMatricula()) != null) {
            // Interrompe o cadastro para evitar matrícula duplicada.
            throw new IllegalArgumentException("Já existe um aluno com a matrícula " + aluno.getMatricula());
        }

        // Pede ao DAO para armazenar o aluno.
        alunoDAO.inserir(aluno);
    }

    // Procura um aluno pela matrícula.
    public Aluno buscarPorMatricula(String matricula) {
        // Delega a busca para a implementação do DAO.
        return alunoDAO.buscarPorMatricula(matricula);
    }

    // Atualiza os dados de um aluno.
    public void atualizar(Aluno aluno) {
        // Valida a média antes de permitir a atualização.
        validarMedia(aluno);
        // Delega a atualização para o DAO.
        alunoDAO.atualizar(aluno);
    }

    // Remove um aluno usando a matrícula.
    public void remover(String matricula) {
        // Delega a remoção para o DAO.
        alunoDAO.remover(matricula);
    }

    // Mostra no console todos os alunos cadastrados.
    public void gerarRelatorio() {
        // Solicita ao DAO a lista de alunos.
        List<Aluno> alunos = alunoDAO.listarTodos();

        // Exibe o título do relatório.
        System.out.println("=== Relatório de Alunos ===");

        // Percorre todos os alunos encontrados.
        for (Aluno aluno : alunos) {
            // Mostra cada aluno usando o método toString().
            System.out.println(aluno);
        }
    }

    // Método privado responsável por validar a média do aluno.
    private void validarMedia(Aluno aluno) {
        // Verifica se a média está abaixo de 0 ou acima de 10.
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            // Lança uma exceção quando a média é inválida.
            throw new IllegalArgumentException("Média inválida: " + aluno.getMedia());
        }
    }
}
