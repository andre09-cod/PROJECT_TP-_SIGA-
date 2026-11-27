package siga;

/**
 * Gera o boleto com a mesma {@link PoliticaDesconto} usada na matrícula, para que
 * os dois valores nunca divirjam.
 */
public class GeradorBoleto {

    /**
     * Calcula o valor do boleto aplicando a política informada.
     *
     * @param aluno           aluno do boleto; não pode ser {@code null} (ver {@link PoliticaDesconto#calcular})
     * @param valorBase       valor cheio em reais; não é validado
     * @param politicaDesconto política a aplicar; não pode ser {@code null}
     * @return valor a pagar, igual ao que {@link Matricula#calcularValor(double)} devolve
     *         quando recebe a mesma política
     * @throws NullPointerException se {@code politicaDesconto} for {@code null}
     */
    public double calcularValorDoBoleto(Aluno aluno, double valorBase,
                                        PoliticaDesconto politicaDesconto) {
        return politicaDesconto.calcular(aluno, valorBase);
    }

    /**
     * Calcula o valor e o escreve na saída padrão no formato {@code [boleto] Nome: R$ 0,00}.
     *
     * <p>O separador decimal depende do idioma configurado na JVM (vírgula em pt-BR,
     * ponto em en-US).</p>
     *
     * @param aluno            aluno do boleto; não pode ser {@code null}
     * @param valorBase        valor cheio em reais; não é validado
     * @param politicaDesconto política a aplicar; não pode ser {@code null}
     * @throws NullPointerException se {@code aluno} ou {@code politicaDesconto} for {@code null}
     */
    public void emitir(Aluno aluno, double valorBase, PoliticaDesconto politicaDesconto) {
        double valor = calcularValorDoBoleto(aluno, valorBase, politicaDesconto);
        System.out.printf("   [boleto] %s: R$ %.2f%n", aluno.getNome(), valor);
    }
}
