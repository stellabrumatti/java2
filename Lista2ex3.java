package colecoes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Lista2ex3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);

        // Criando um Set de inteiros
        Set<Integer> numeros = new HashSet<>();

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            int valor = leia.nextInt();
            numeros.add(valor); // Se for repetido, o Set ignora
        }

        // Usando Iterator para percorrer o Set
        Iterator<Integer> it = numeros.iterator();

        System.out.println("\nListar dados do Set:");
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        leia.close();

	}

}
