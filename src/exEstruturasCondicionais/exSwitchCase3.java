package exEstruturasCondicionais;

import java.util.Scanner;

public class exSwitchCase3 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		float n1, n2, total;
		int opcao;
		
		System.out.println("Operações");
		System.out.println(" Digite 1 para Soma");
		System.out.println(" Digite 2 para Subtração");
		System.out.println(" Digite 3 para Multiplicação");
		System.out.println(" Digite 4 para Divisão");
		
		System.out.println("Digite o primeiro número: ");
		n1 = leia.nextFloat();
		
		System.out.println("Digite o segundo número: ");
		n2 = leia.nextFloat();
		
		System.out.println("Digite a operação: ");
		opcao = leia.nextInt();
		
		
		
		switch (opcao) {
		case 1: 
			total = n1+n2;
			System.out.println("A soma dos valores é: " + total);
			break;
		
		case 2:
			total = n1-n2;
			System.out.println("A Subtração dos valores é: " + total);
			break;
			
		case 3:
			total = n1*n2;
			System.out.println("A multiplicação dos valores é: " + total);
			break;
			
		case 4:
			total = n1/n2;
			System.out.println("A divisão dos valores é: " + total);
			break;
			
		default:
			System.out.println("Opção inválida!");
		}
	}

}
