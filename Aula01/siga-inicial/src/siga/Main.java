package siga;

/**
 * Ponto de entrada do SIGA na Aula 1: demonstra o encapsulamento validado e a herança.
 *
 * <p>As médias -5 e 15 são rejeitadas pelos setters de {@link Aluno}; o valor anterior
 * é mantido e uma mensagem é escrita na saída padrão.</p>
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Sistema de Gestão Acadêmica Simplificado ===");
        System.out.println("Versão refatorada (Aula 1): encapsulamento e herança\n");

        Aluno a1 = new Aluno();
        a1.setNome("Maria Silva");
        a1.setMatricula("2026001");
        a1.setMedia(8.5);
        a1.setAtivo(true);

        // Estado inválido agora é rejeitado pelo setter, que mantém o valor anterior.
        Aluno a2 = new Aluno();
        a2.setNome("João Souza");
        a2.setMatricula("2026002");
        a2.setMedia(-5);
        a2.setAtivo(true);

        a1.setMedia(15);

        imprimirAluno(a1);
        imprimirAluno(a2);

        Professor p1 = new Professor();
        p1.setNome("Ana Pereira");
        p1.setDisciplina("Técnicas de Programação II");
        System.out.println("Professor: " + p1.getNome() + " (" + p1.getDisciplina() + ")");

        Turma turma = new Turma();
        turma.setCodigo("DSM-2A");
        turma.setDisciplina("Técnicas de Programação II");
        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);
        System.out.println("Turma " + turma.getCodigo() + " com "
                + turma.getAlunos().size() + " aluno(s).");
    }

    // Método utilitário para exibir os dados de um aluno.
    private static void imprimirAluno(Aluno aluno) {
        System.out.println("Aluno: " + aluno.getNome()
                + " | Matrícula: " + aluno.getMatricula()
                + " | Média: " + aluno.getMedia()
                + " | Ativo: " + (aluno.isAtivo() ? "sim" : "não"));
    }
}
