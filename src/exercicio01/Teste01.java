package exercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste01 {

    public static void main(String[] args) {

        List<Candidatos> lista = new ArrayList<>();

        lista.add(new Candidatos("Carlos", 9.8, 10));
        lista.add(new Candidatos("Adriano", 5, 3));
        lista.add(new Candidatos("Luísa", 7.5, 9));
        lista.add(new Candidatos("Ricardo", 2.78, 5));
        lista.add(new Candidatos("Gabriel", 10, 12));
        lista.add(new Candidatos("Bruna", 9.8, 15));
        lista.add(new Candidatos("Nestor", 7.5, 9));

        // Critério de ordenação
        Comparator<Candidatos> criterio = Comparator.comparing(Candidatos::getNota)
                .thenComparing(Candidatos::getAnosEsperiencia).reversed()
                .thenComparing(Candidatos::getNome);

        // Aplicar o critério de ordenação
        lista.sort(criterio);

        // Lista de candidatos após aplicar o critério de ordenação
        lista.forEach(candidatos -> System.out.println(candidatos));

    }// main

}// class
