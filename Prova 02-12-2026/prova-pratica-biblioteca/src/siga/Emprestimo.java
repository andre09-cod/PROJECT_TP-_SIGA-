package siga;

public class Emprestimo {

    private final Leitor solicitante;
    private final Exemplar item;
    private FaseEmprestimo fase;

    public Emprestimo(Leitor solicitante, Exemplar item) {
        this.solicitante = solicitante;
        this.item = item;
        this.fase = new Reservado();
    }

    public String getSituacao() {
        return fase.nome();
    }

    public void emprestar() {
        fase = fase.emprestar();
    }

    public void restituir() {
        fase = fase.restituir();
    }

    public void anular() {
        fase = fase.anular();
    }

    public Leitor getSolicitante() {
        return solicitante;
    }

    public Exemplar getExemplar() {
        return item;
    }
}
