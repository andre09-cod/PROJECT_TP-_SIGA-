package siga; // Define que a classe pertence ao pacote siga.

 // Classe principal usada para executar e demonstrar a atividade.
public class Main {

    // Método principal: é o ponto de entrada da aplicação Java.
    public static void main(String[] args) {
        // Exibe o título da atividade no console.
        System.out.println("=== SIGA - Atividade de Persistência e DAO ===\n");

        // Cria a primeira implementação do DAO, usando Map em memória.
        AlunoDAO daoMemoria = new AlunoDAOMemoria();

        // Cria o serviço de negócio recebendo a interface AlunoDAO.
        ServicoMatricula servico = new ServicoMatricula(daoMemoria);

        // Cria Maria e solicita ao serviço que faça a matrícula.
        servico.matricular(new Aluno("Maria Silva", "2026001", 8.5));

        // Cria João e solicita ao serviço que faça a matrícula.
        servico.matricular(new Aluno("João Souza", "2026002", 6.0));

        // Solicita ao serviço que mostre o relatório.
        servico.gerarRelatorio();

        // Exibe uma mensagem antes de realizar uma busca.
        System.out.println("\nBusca por matrícula 2026001:");

        // Busca Maria pela matrícula e mostra o resultado.
        System.out.println(servico.buscarPorMatricula("2026001"));

        // Cria uma linha em branco no console.
        System.out.println();

        // Inicia um bloco para tratar a exceção da média inválida.
        try {
            // Tenta matricular um aluno com média -1, que é inválida.
            servico.matricular(new Aluno("Teste Inválido", "2026003", -1));
        } catch (IllegalArgumentException e) {
            // Mostra a mensagem quando a regra de negócio rejeita a média.
            System.out.println("Regra de negócio funcionou: " + e.getMessage());
        }

        // Mostra que a implementação do DAO será trocada.
        System.out.println("\n=== Trocando a implementação do DAO ===");

        // Cria uma segunda implementação do DAO, agora baseada em List.
        AlunoDAO outroDAO = new AlunoDAOLista();

        // Cria outro serviço usando a mesma classe de negócio.
        ServicoMatricula outroServico = new ServicoMatricula(outroDAO);

        // Cadastra Ana usando a nova implementação do DAO.
        outroServico.matricular(new Aluno("Ana Lima", "2026004", 9.0));

        // Cadastra Carlos usando a nova implementação do DAO.
        outroServico.matricular(new Aluno("Carlos Souza", "2026005", 7.5));

        // Mostra o relatório usando a nova implementação.
        outroServico.gerarRelatorio();

        // Confirma que o mesmo serviço funcionou com dois DAOs diferentes.
        System.out.println("\nA mesma classe ServicoMatricula funcionou com duas implementações diferentes de AlunoDAO.");

        // Reforça que a regra de negócio não conhece SQL nem detalhes do armazenamento.
        System.out.println("A regra de negócio não conhece SQL nem a estrutura de armazenamento.");
    }
}
