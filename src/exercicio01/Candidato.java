package exercicio01;

public class Candidato {
    private String nome;
    private double nota;
    private int anoExperiencia;

    public Candidato(String nome, double nota, int anoExperiencia) {
        this.nome = nome;
        this.nota = nota;
        this.anoExperiencia = anoExperiencia;
    }

    @Override
    public String toString() {
        return String.format("Nome = %s | Nota = %.1f |  Anos de Experiência = %d", nome, nota, anoExperiencia );
        //%1.f = numero decimal com um numero depois da virgula
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public double getAnoExperiencia() {
        return anoExperiencia;
    }

    public void setAnoExperiencia(int anoExperiencia) {
        this.anoExperiencia = anoExperiencia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
