package siga;

/**
 * Estratégia de desconto: decide quanto o aluno paga a partir de um valor-base.
 *
 * <p>Cada implementação conhece uma única regra (por exemplo, 50% para bolsistas)
 * e devolve o valor-base inalterado quando o aluno não se enquadra nela.
 * O percentual de cada regra existe somente na sua classe.</p>
 */
public interface PoliticaDesconto {

    /**
     * Calcula o valor final a pagar, já com o desconto desta política.
     *
     * @param aluno     aluno cujo perfil (bolsista, servidor ou egresso) é consultado;
     *                  não pode ser {@code null}, exceto para {@link SemDesconto}, que o ignora
     * @param valorBase valor cheio em reais, em geral maior ou igual a zero;
     *                  o valor <b>não é validado</b>: um valor negativo gera resultado
     *                  negativo proporcional
     * @return {@code valorBase * (1 - percentual)} se o aluno se enquadra na política;
     *         caso contrário, o próprio {@code valorBase}
     * @throws NullPointerException se {@code aluno} for {@code null} e a política consultar o aluno
     */
    double calcular(Aluno aluno, double valorBase);
}
