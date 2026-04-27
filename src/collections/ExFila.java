package collections;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ExFila {

	public static void main(String[] args) {

		Queue<String> fila = new LinkedList<String>();
		Scanner leia = new Scanner(System.in);
		int opcao = 0;
		String nome;
		
		do {
		System.out.println("\nDigite a opção desejada: ");
		System.out.println("\n1 - Adicionar cliente na fila ");
		System.out.println("2 - Listar todos os clientes ");
		System.out.println("3 - Retirar cliente da fila ");
		System.out.println("0 - Sair \n");
		
		
		if (leia.hasNextInt()) {
		opcao = leia.nextInt();
		
		
		switch (opcao){
		case 1: 
			System.out.println("Digite seu nome: ");
			nome = leia.next();
			fila.add(nome);	
			System.out.println("Cliente adicionado!");
			break;
			
		case 2:
			
			System.out.println("Lista de clientes na fila: " + fila);
			break;
			
		case 3:
			System.out.println("Cliente chamado! " + fila.poll());
			break;
					
		}
		} else {
			System.out.println("Digite a opção desejada: ");
		}
		} while (opcao != 0);
		System.out.println("Programa finalizado!");
		}
		
	}


