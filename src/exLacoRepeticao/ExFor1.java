package exLacoRepeticao;

import java.util.Scanner;

public class ExFor1 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		
		int contador, numero = 0, par = 0, impar = 0;
		
		for (contador = 1; contador <= 10; contador ++) {
			System.out.println("Digite o " + contador + "° numero");
			numero = leia.nextInt();
		
		
			if (numero %2 ==0) {
				par++;
				
			} else {
				impar++;
			}
				}
			System.out.println("Total de números pares: " + par);
			System.out.println("Total de números ímpares: " + impar);
				
			}
		}



