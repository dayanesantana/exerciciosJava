package exLacoRepeticao;

import java.util.Scanner;

public class exWhile1 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		int idade, continua = 1, menor = 0, maior = 0;
		
		while (continua >0) {
			
			System.out.println("Digite uma idade: ");
			idade = leia.nextInt();
			
						
			System.out.println("Deseja continuar? Digite um número maior que 0: ");
			continua = leia.nextInt();
			
			if (idade>=0 && idade<21) {
				menor++;
			} else if (idade >21 && idade <50) {
				
			} else {
				maior++;
			}
		}
		System.out.println("Total de pessoas menores de 21 anos: " + menor);
		System.out.println("total de pessoas maiores de 50 anos: " + maior);
	}

}
