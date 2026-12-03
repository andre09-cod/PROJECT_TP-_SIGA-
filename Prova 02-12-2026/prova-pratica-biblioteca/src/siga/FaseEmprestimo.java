package siga;

public interface FaseEmprestimo {

    String nome();

    default FaseEmprestimo emprestar() {
        throw recusar("emprestar");
    }

    default FaseEmprestimo restituir() {
        throw recusar("restituir");
    }

    default FaseEmprestimo anular() {
        throw recusar("anular");
    }

    default IllegalStateException recusar(String operacao) {
        return new IllegalStateException(
                "Nao e possivel " + operacao + " em " + nome() + ".");
    }
}
