package exEntradaSaida;

import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		float bruto, addNoturno, extras, descontos, liquido;
		
		System.out.println("Digite seu salário bruto: ");
		bruto = leia.nextFloat();
		
		System.out.println("Digite seu adicional noturno: ");
		addNoturno = leia.nextFloat();
		
		System.out.println("Digite suas horas extras: ");
		extras = leia.nextFloat();
		
		System.out.println("Digite seu descontos: ");
		descontos = leia.nextFloat();
		
		liquido = bruto + addNoturno + (extras*5) - descontos;
		System.out.println("Seu salário líquido é: " + liquido);
	}

}
