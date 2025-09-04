package exercicio01;

public class Candidatos {

    private String nome;
    private double nota;
    private int anosExperiencia;

    public Candidatos(String nome, double nota, int anosExperiencia) {
        this.nome = nome;
        this.nota = nota;
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public String toString() {

        return (String.format("Nome: %s | Nota: %.1f | Anos de experiência: %d", nome, nota, anosExperiencia));

    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public int getAnosEsperiencia() {
        return anosExperiencia;
    }

    public void setAnosEsperiencia(int anosEsperiencia) {
        this.anosExperiencia = anosEsperiencia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}// class
