package siga;

import java.util.List;

public class RelatorioColecao {

    private final FonteExemplares fonte;

    public RelatorioColecao(FonteExemplares fonte) {
        this.fonte = fonte;
    }

    public List<Exemplar> listarTodos() {
        return fonte.listarTodos();
    }

    public void imprimir() {
        System.out.println("   Situacao segundo o relatorio:");
        for (Exemplar item : listarTodos()) {
            System.out.println("     " + item + " - "
                    + (item.isDisponivel() ? "disponivel" : "baixado"));
        }
    }
}
