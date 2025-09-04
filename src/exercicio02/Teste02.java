package exercicio02;

import java.util.HashSet;
import java.util.Set;

public class Teste02 {

    public static void main(String[] args) {

        Set<Alunos> turmaBD = new HashSet<>();
        turmaBD.add(new Alunos(10, "Carlos", "SI"));
        turmaBD.add(new Alunos(20, "Antonela", "Engenharia"));
        turmaBD.add(new Alunos(10, "Ricardo", "ADM"));

        Set<Alunos> turmaED = new HashSet<>();
        turmaED.add(new Alunos(20, "Antonela", "Engenharia"));
        turmaED.add(new Alunos(30, "Marcus", "SI"));

        turmaBD.forEach(alunos -> System.out.println(alunos));

    }// main

}// class
