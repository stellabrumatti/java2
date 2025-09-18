package colecoes;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueAtividade1Fila {

	public static void main(String[] args) {
		
		 Scanner leia = new Scanner(System.in);
	        Queue<String> fila = new LinkedList<>();
	        int opcao;

	        do {
	            System.out.println("\nMenu:");
	            System.out.println("1 - Adicionar Cliente na Fila");
	            System.out.println("2 - Listar todos os Clientes");
	            System.out.println("3 - Retirar Cliente da Fila");
	            System.out.println("0 - Sair");
	            System.out.print("Digite a opção desejada: ");
	            opcao = leia.nextInt();
	            leia.nextLine(); // Consumir quebra de linha

	            switch (opcao) {
	                case 1:
	                    System.out.print("Digite o nome do cliente: ");
	                    String nome = leia.nextLine();
	                    fila.add(nome);
	                    System.out.println("Cliente adicionado!");
	                    break;

	                case 2:
	                    if (fila.isEmpty()) {
	                        System.out.println("A fila está vazia!");
	                    } else {
	                        System.out.println("Lista de Clientes na Fila:");
	                        for (String cliente : fila) {
	                            System.out.println(cliente);
	                        }
	                    }
	                    break;

	                case 3:
	                    if (fila.isEmpty()) {
	                        System.out.println("A fila está vazia!");
	                    } else {
	                        String chamado = fila.poll();
	                        System.out.println("O cliente " + chamado + " foi chamado!");
	                    }
	                    break;

	                case 0:
	                    System.out.println("Programa finalizado!");
	                    break;

	                default:
	                    System.out.println("Opção inválida! Tente novamente.");
	            }
	        } while (opcao != 0);

	        leia.close();

	}

}
