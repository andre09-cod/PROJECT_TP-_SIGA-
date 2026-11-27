package siga.matricula;

import siga.fonte.Aluno;
import java.util.List;

/**
 * Fachada (Facade): oferece à tela uma única operação e esconde a ordem
 * importar &rarr; gerar relatório.
 */
public class FachadaMatricula {
    private final ImportadorAlunos importador;
    private final RelatorioSituacao relatorio;

    /**
     * Monta a fachada com os dois serviços que ela coordena.
     *
     * @param importador obtém os alunos da fonte; não pode ser {@code null}
     * @param relatorio  monta o texto do relatório; não pode ser {@code null}
     */
    public FachadaMatricula(ImportadorAlunos importador, RelatorioSituacao relatorio) {
        this.importador = importador;
        this.relatorio = relatorio;
    }

    /**
     * Importa os alunos e devolve o relatório de situação (média &ge; 6,0 é "Aprovado",
     * caso contrário "Em recuperação").
     *
     * @return texto do relatório, uma linha por aluno, com cabeçalho
     * @throws IllegalArgumentException se a fonte de alunos tiver um registro inválido;
     *                                  a exceção não é tratada aqui e chega à tela
     */
    public String executarMatricula() {
        List<Aluno> alunos = importador.importar();
        return relatorio.gerar(alunos);
    }
}
