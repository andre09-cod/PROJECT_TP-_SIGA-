package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Mantém a lista de observadores e os notifica, um a um, sem deixar que a falha
 * de um interrompa os demais (papel Subject do Observer).
 *
 * <p>A notificação é síncrona e segue a ordem em que os observadores foram registrados.
 * A classe não é segura para uso concorrente.</p>
 */
public class PublicadorMatricula {
    private final List<ObservadorMatricula> observadores = new ArrayList<>();

    /**
     * Registra um observador no fim da fila de notificação.
     *
     * @param observador reação a registrar; não deve ser {@code null}. O valor
     *                   <b>não é validado</b>: um {@code null} fica registrado e, a cada
     *                   publicação, gera um aviso de falha sem interromper os demais
     */
    public void adicionarObservador(ObservadorMatricula observador) {
        observadores.add(observador);
    }

    /**
     * Notifica todos os observadores registrados, na ordem de registro.
     *
     * <p>Se um observador lançar {@link RuntimeException}, a mensagem é escrita na saída
     * padrão com o prefixo {@code [aviso]} e a notificação continua com o próximo.
     * Erros que não sejam {@code RuntimeException} (por exemplo, {@link Error}) não são
     * capturados e interrompem a publicação.</p>
     *
     * @param evento evento entregue a cada observador
     */
    public void publicar(EventoMatricula evento) {
        for (ObservadorMatricula observador : observadores) {
            try {
                observador.atualizar(evento);
            } catch (RuntimeException erro) {
                System.out.println("   [aviso] uma reação falhou: " + erro.getMessage());
            }
        }
    }
}
