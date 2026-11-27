package siga;

/**
 * Único lugar que decide qual {@link PoliticaDesconto} vale para cada aluno.
 *
 * <p>A prioridade é fixa: bolsista, depois servidor, depois egresso e, por último,
 * sem desconto. Um aluno com mais de um perfil recebe apenas a política de maior prioridade
 * (os descontos não se acumulam).</p>
 */
public class SelecionadorPoliticaDesconto {

    /**
     * Escolhe a política do aluno pela prioridade bolsista &gt; servidor &gt; egresso.
     *
     * @param aluno aluno a avaliar; não pode ser {@code null}
     * @return uma nova instância da política escolhida; nunca {@code null}
     *         ({@link SemDesconto} quando o aluno não tem nenhum benefício)
     * @throws NullPointerException se {@code aluno} for {@code null}
     */
    public PoliticaDesconto selecionar(Aluno aluno) {
        if (aluno.isBolsista()) {
            return new DescontoBolsista();
        } else if (aluno.isServidor()) {
            return new DescontoServidor();
        } else if (aluno.isEgresso()) {
            return new DescontoEgresso();
        }
        return new SemDesconto();
    }
}
