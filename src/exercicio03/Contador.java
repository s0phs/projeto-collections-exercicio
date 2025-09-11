package exercicio03;

import java.util.*;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //OBS: Map é a tupla do python
        Map<Character, Integer> contador = new HashMap<>();//Character é a classe de objeto do tipo char
        String frase;

        System.out.print("Frase --> ");
        frase = sc.nextLine();

        for(char c : frase.toLowerCase().toCharArray()){//"toCharArray" para converter a String frase em um vetor de caracteres
            if(Character.isLetter(c)){//verifica se "c" é uma letra, retorna boolean
                contador.put(c, contador.getOrDefault(c,0) + 1);
            }
        }

        // ordenar as chaves em uma árvore rubro-negra
        Set<Character> chave = contador.keySet();
        TreeSet<Character> tree = new TreeSet<>(chave);

        tree.forEach(c -> System.out.println(c + " --> " + contador.get(c)));
    }
}
