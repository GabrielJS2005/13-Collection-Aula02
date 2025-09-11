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

        //turmaBD.forEach(alunos -> System.out.println(alunos));

        // Lista de todos os alunos matrículados
        System.out.println("--- Lista de todos os alunos que estão matrículados: ---");

        Set<Alunos> uniao = new HashSet<>(turmaBD);

        uniao.addAll(turmaED);
        uniao.forEach(alunos -> System.out.println(alunos));

        System.out.println("");

        // Listagem de todos os alunos que fazem as duas disciplinas
        System.out.println("--- Lista dos alunos que estão matrículados em BD e ED: ---");

        Set<Alunos> nasDuas = new HashSet<>(turmaBD);

        nasDuas.retainAll(turmaED);
        nasDuas.forEach(alunos -> System.out.println(alunos));

        System.out.println("");

        // Listagem dos alunos matrículados apenas em banco de dados
        System.out.println("--- Lista dos alunos que estão matrículados apenas em BD: ---");

        Set<Alunos> apenasBD = new HashSet<>(turmaBD);

        apenasBD.removeAll(turmaED);
        apenasBD.forEach(alunos -> System.out.println(alunos));

    }// main

}// class
