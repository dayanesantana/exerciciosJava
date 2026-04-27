package collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ExPilha {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		Deque<String> pilha = new ArrayDeque<String>();

		int opcao = 0;
		String livro;

		do {
			System.out.println("\nDigite a opção desejada: ");
			System.out.println("1 - Adicionar livro na pilha");
			System.out.println("2 - Listar todos os livros");
			System.out.println("3 - Retirar livro da pilha");
			System.out.println("0 - Sair");

			if (leia.hasNextInt()) {
				opcao = leia.nextInt();
				leia.nextLine();

				switch (opcao) {
				case 1:
					System.out.println("Digite o nome do livro: ");
					livro = leia.nextLine();
					pilha.push(livro);
					System.out.println("Livro adicionado com sucesso!");
					break;

				case 2:
					System.out.println("Pilha atualizada: " + pilha);
					break;

				case 3:
					System.out.println("Livro retirado: " + pilha.pop());
					break;

				}
			} else {
				System.out.println("Digite a opção desejada: ");
			}
		} while (opcao != 0);
		System.out.println("Programa finalizado!");
	}

}
