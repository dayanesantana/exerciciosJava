package vetores;

import java.util.Scanner;

public class ExVetores1 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int vetorNum[] = { 33, 2, 37, 84, 5, 28, 10, 4, 11, 8 };
		int numero, resultado = -1;
		boolean encontrou = false;

		System.out.println("\nDigite o número que deseja encontrar: ");
		numero = leia.nextInt();

		for (int num = 0; num < 10; num++) {
			if (numero == vetorNum[num]) {
				encontrou = true;
				resultado = num;
			}
		}
		
		if (encontrou == true) {
			System.out.println("O número " + numero + " está localizado na posição: " + resultado);
			
		} else {
			System.out.println("o número " + numero + " não foi encontrado!");
		
		}
	}

}
