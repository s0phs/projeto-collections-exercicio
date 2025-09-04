package exercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Candidato> lista = new ArrayList<>();
        lista.add(new Candidato("Alberto", 6.5, 12));
        lista.add(new Candidato("Bob", 9.7, 5));
        lista.add(new Candidato("Carla", 7, 12));
        lista.add(new Candidato("Dani", 9.7, 20));

        // critério de ordenação
        Comparator<Candidato> criterio = Comparator.comparing(Candidato::getNota)
                .thenComparing(Candidato::getAnoExperiencia).reversed()
                .thenComparing(Candidato::getNome);


        // aplicar o critério de ordenação
        lista.sort(criterio);

        // lista de candidatos após aplicar o critério de ordenação
        lista.forEach(candidato -> System.out.println(candidato));


    }
}
