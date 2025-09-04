package exercicio02;

import java.util.Objects;

public class Alunos {

    private long rm;
    private String nome;
    private String curso;

    public Alunos(long rm, String nome, String curso) {
        this.rm = rm;
        this.nome = nome;
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Alunos{" +
                "rm=" + rm +
                ", nome='" + nome + '\'' +
                ", curso='" + curso + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Alunos alunos)) return false;
        return rm == alunos.rm;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rm);
    }

    public long getRm() {
        return rm;
    }

    public void setRm(long rm) {
        this.rm = rm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

}// class
