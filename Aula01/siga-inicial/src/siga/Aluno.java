package siga;

/**
 * Aluno do SIGA: uma {@link Pessoa} com matrícula, média e situação (ativo ou não).
 *
 * <p>Os atributos são privados e os setters validam o valor: matrícula não pode ser
 * vazia e a média deve estar entre 0 e 10 (inclusive). Um valor inválido <b>não lança
 * exceção</b>: o setter escreve uma mensagem na saída padrão e mantém o valor anterior.</p>
 */
public class Aluno extends Pessoa {

    private String matricula;
    private double media;
    private boolean ativo;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula != null && !matricula.trim().isEmpty()) {
            this.matricula = matricula;
        } else {
            System.out.println("A matrícula não pode ser vazia.");
        }
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        if (media >= 0 && media <= 10) {
            this.media = media;
        } else {
            System.out.println("A média deve estar entre 0 e 10.");
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}

