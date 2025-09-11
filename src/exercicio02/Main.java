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
        turmaBD.add(new Aluno(54321,"João","SI"));//rm repetido

        Set<Aluno> turmaED = new HashSet<>();
        turmaED.add(new Aluno(55555,"Ana","TI"));
        turmaED.add(new Aluno(57888,"Dani","Engenharia"));

        // listagem de todos os alunos matriculados
        System.out.println("--- Lista de todos os alunos matriculados");
        Set<Aluno> uniao = new HashSet<>(turmaBD);
        uniao.addAll(turmaED);//ele adiciona tudo, mas não repete valores iguais
        uniao.forEach(aluno -> System.out.println(aluno));

        // listagem de todos os alunos que fazem as duas disciplinas
        System.out.println("\n--- Lista dos alunos matriculados em BD e ED");
        Set<Aluno> nasDuas = new HashSet<>(turmaBD);
        nasDuas.retainAll(turmaED);
        nasDuas.forEach(aluno -> System.out.println(aluno));

        //listagem dos alunos matriculados apenas em Banco de Dados
        System.out.println("\n--- Lista dos alunos matriculados apenas em BD");
        Set<Aluno> soBD = new HashSet<>(turmaBD);
        soBD.removeAll(turmaED);
        soBD.forEach(aluno -> System.out.println(aluno));

    }
}
