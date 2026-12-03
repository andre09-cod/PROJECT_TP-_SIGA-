package siga;

public class Emprestado implements FaseEmprestimo {

    @Override
    public String nome() {
        return "EMPRESTADO";
    }

    @Override
    public FaseEmprestimo restituir() {
        return new Encerrado();
    }
}
