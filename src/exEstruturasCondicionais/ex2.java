package exEstruturasCondicionais;

import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		String nome;
		 int idade;
		 boolean primeira;
		 
		 System.out.println("Digite seu nome: ");
		 nome = leia.next();
		 
		 System.out.println("Digite sua idade: ");
		 idade = leia.nextInt();
		 
		 System.out.println("Primeira doação de sangue? ");
		 primeira = leia.hasNext();
		 
		 if (idade >=18 && idade <60) {
			 System.out.println(nome + " está apto para doação.");
		 } else if (idade >=60 && idade <69 && !primeira == true) {
			 System.out.println(nome + " está apto para doação.");
			
			 } else {
				 System.out.println(nome + " não está apto para doação.");
		 }
	}

}
