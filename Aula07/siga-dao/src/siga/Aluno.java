package siga; // Define que a classe pertence ao pacote siga.

 // Esta classe representa a entidade Aluno do sistema.
public class Aluno {
    // Guarda o nome do aluno e não pode ser alterado depois da criação.
    private final String nome;
    // Guarda a matrícula do aluno e não pode ser alterada depois da criação.
    private final String matricula;
    // Guarda a média do aluno e não pode ser alterada depois da criação.
    private final double media;

    // Construtor usado para criar um novo objeto Aluno.
    public Aluno(String nome, String matricula, double media) {
        // Recebe o nome informado e armazena no atributo da classe.
        this.nome = nome;
        // Recebe a matrícula informada e armazena no atributo da classe.
        this.matricula = matricula;
        // Recebe a média informada e armazena no atributo da classe.
        this.media = media;
    }

    // Retorna o nome do aluno para quem precisar consultar esse dado.
    public String getNome() {
        // Devolve o valor armazenado em nome.
        return nome;
    }

    // Retorna a matrícula do aluno.
    public String getMatricula() {
        // Devolve o valor armazenado em matricula.
        return matricula;
    }

    // Retorna a média do aluno.
    public double getMedia() {
        // Devolve o valor armazenado em media.
        return media;
    }

    // Define como o objeto Aluno será mostrado quando virar texto.
    @Override
    public String toString() {
        // Monta uma descrição com matrícula, nome e média.
        return matricula + " - " + nome + " (média " + media + ")";
    }
}
