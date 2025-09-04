package exercicio02;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Aluno> turmaBD = new HashSet<>();
        turmaBD.add(new Aluno(55555,"Ana","TI"));
        turmaBD.add(new Aluno(54321,"Pedro","SI"));
        turmaBD.add(new Aluno(54321,"João","SI"));

        Set<Aluno> turmaED = new HashSet<>();
        turmaED.add(new Aluno(55555,"Ana","TI"));
        turmaED.add(new Aluno(57888,"Dani","Engenharia"));

        turmaBD.forEach(aluno -> System.out.println(aluno));




    }
}
