package exEstruturasCondicionais;

import java.util.Scanner;

public class exSwitchCase1 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		int opcao;
		float codigo, quantidade, total;
		
		System.out.println("######## Menu #######");
		
		System.out.println("1. Cachorro quente - R$10,00");
		System.out.println("2. X-Salada - R$15,00");
		System.out.println("3. X-Bacon - R$18,00");
		System.out.println("4. Bauru - R$12,00");
		System.out.println("5. Refrigerante - R$8,00");
		System.out.println("6. Suco de laranja - R$13,00");
			
		System.out.println("Digite o código do produto: ");
		opcao = leia.nextInt();
		System.out.println("Digite a quantidade: ");
		quantidade = leia.nextFloat();
		
		
		switch (opcao) {
		case 1: 
			total = quantidade*10f;
			System.out.println("Produto: Cachorro quente. Valor da compra: R$" + total);
			break;
			
		case 2: 
			total = quantidade*15f;
			System.out.println("Produto: X-Salada. Valor da compra: R$" + total);
			break;
			
		case 3: 
			total = quantidade*18f;
			System.out.println("Produto: X-Bacon. Valor da compra: R$" + total);
			break;
			
		case 4: 
			total = quantidade*12f;
			System.out.println("Produto: Bauru. Valor da compra: R$" + total);
			break;	
			
		case 5: 
			total = quantidade*8f;
			System.out.println("Produto: Refrigerante. Valor da compra: R$" + total);
			break;
			
		case 6: 
			total = quantidade*13f;
			System.out.println("Produto: Suco de laranja. Valor da compra: R$" + total);
			break;
			
		default:
			System.out.println("opção inválida");
		}
	}

}
