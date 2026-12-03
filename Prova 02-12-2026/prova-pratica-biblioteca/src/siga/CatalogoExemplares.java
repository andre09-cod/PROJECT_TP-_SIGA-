package siga;

import java.util.ArrayList;
import java.util.List;

public class CatalogoExemplares {

    private final FonteExemplares fonte;

    public CatalogoExemplares(FonteExemplares fonte) {
        this.fonte = fonte;
    }

    public List<Exemplar> listarDisponiveis() {
        List<Exemplar> disponiveis = new ArrayList<>();
        for (Exemplar item : fonte.listarTodos()) {
            if (item.isDisponivel()) {
                disponiveis.add(item);
            }
        }
        return disponiveis;
    }
}
