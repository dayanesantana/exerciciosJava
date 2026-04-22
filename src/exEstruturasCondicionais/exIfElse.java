package exEstruturasCondicionais;

import java.util.Scanner;

public class exIfElse {

	public static void main(String[] args) {
		
		int n1, n2, n3, res;

		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite o número A: ");
		n1 = leia.nextInt();
		
		System.out.println("Digite número B: ");
		n2 = leia.nextInt();
		
		System.out.println("Digite o número C: ");
		n3 = leia.nextInt();
		
		res = n1+n2;
		
		if (res > n3) {
			System.out.println("A soma de A+B é maior que C.");
		} else if (res == n3) {
			System.out.println("A soma de A+B é igual a C.");
		} else {
			System.out.println("A soma de A+B é menor que C.");
		}
	}

}
