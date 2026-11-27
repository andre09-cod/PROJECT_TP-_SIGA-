package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Ponto de entrada para matricular alunos: registra a matrícula e delega as reações
 * ao {@link PublicadorMatricula}.
 *
 * <p>No construtor já ficam registradas quatro reações: e-mail, painel de vagas, aviso
 * da coordenação e auditoria, nessa ordem. Reações extras são acrescentadas com
 * {@link #adicionarObservador(ObservadorMatricula)}, sem alterar esta classe.</p>
 */
public class FachadaMatricula {
    private final List<Matricula> armazem = new ArrayList<>();
    private final PublicadorMatricula publicador = new PublicadorMatricula();

    /** Cria a fachada já com as quatro reações iniciais registradas. */
    public FachadaMatricula() {
        publicador.adicionarObservador(new NotificadorEmail());
        publicador.adicionarObservador(new PainelVagas());
        publicador.adicionarObservador(new AvisoCoordenacao());
        publicador.adicionarObservador(new RegistroAuditoria());
    }

    /**
     * Registra uma reação adicional, executada depois das já existentes.
     *
     * @param observador reação a acrescentar; não deve ser {@code null}
     *                   (ver {@link PublicadorMatricula#adicionarObservador})
     */
    public void adicionarObservador(ObservadorMatricula observador) {
        publicador.adicionarObservador(observador);
    }

    /**
     * Registra a matrícula do aluno na turma e notifica os observadores.
     *
     * <p>A matrícula é gravada <b>antes</b> da notificação; portanto, a falha de uma
     * reação nunca impede o registro. Os argumentos <b>não são validados</b>: um
     * {@code aluno} nulo é gravado e faz as reações falharem (cada falha é isolada).</p>
     *
     * @param aluno            aluno a matricular; não deve ser {@code null}
     * @param codigoTurma      código da turma, por exemplo {@code "DSM-2A"}
     * @param turmaLotada      {@code true} se a turma está lotada; é repassado aos
     *                         observadores (a {@link AvisoCoordenacao} usa esse dado)
     * @param politicaDesconto política que a matrícula usará em {@link Matricula#calcularValor(double)};
     *                         não deve ser {@code null}, ou o cálculo posterior falhará
     * @return a matrícula criada e já armazenada
     */
    public Matricula matricular(Aluno aluno, String codigoTurma, boolean turmaLotada,
                                PoliticaDesconto politicaDesconto) {
        Matricula nova = new Matricula(aluno, codigoTurma, politicaDesconto);
        armazem.add(nova);
        publicador.publicar(new EventoMatricula(nova, turmaLotada));
        return nova;
    }

    /**
     * Lista as matrículas registradas, da mais antiga para a mais recente.
     *
     * @return nova lista (cópia); alterá-la não afeta o armazenamento interno
     */
    public List<Matricula> listar() {
        return new ArrayList<>(armazem);
    }
}
