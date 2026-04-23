package exLacoRepeticao;

import java.util.Scanner;

public class exDoWhile1 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		int numero = 1, soma = 0;
		
		do {
			System.out.println("Digite um número: ");
			numero = leia.nextInt();
				
			if(numero>=1) {
				soma += numero;
			}
		} while (numero != 0);
		System.out.println("A soma dos números positivos é: " + soma);
	} 

}
