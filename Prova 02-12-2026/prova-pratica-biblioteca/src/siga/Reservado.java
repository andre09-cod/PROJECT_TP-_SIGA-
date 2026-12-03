package siga;

public class Reservado implements FaseEmprestimo {

    @Override
    public String nome() {
        return "RESERVADO";
    }

    @Override
    public FaseEmprestimo emprestar() {
        return new Emprestado();
    }

    @Override
    public FaseEmprestimo anular() {
        return new Encerrado();
    }
}
