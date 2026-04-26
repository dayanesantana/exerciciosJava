package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ExArrayList {

	public static void main(String[] args) {
		
		String c1, c2, c3, c4, c5;

		ArrayList <String> cores = new ArrayList<String>();
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite uma cor: ");
		c1 = leia.nextLine();
		
		System.out.println("Digite uma cor: ");
		c2 = leia.nextLine();
		
		System.out.println("Digite uma cor: ");
		c3 = leia.nextLine();
		
		System.out.println("Digite uma cor: ");
		c4 = leia.nextLine();
		
		System.out.println("Digite uma cor: ");
		c5 = leia.nextLine();
		
		cores.add(c1);
		cores.add(c2);
		cores.add(c3);
		cores.add(c4);
		cores.add(c5);
		
		System.out.println("As cores adicionadas foram: " + cores);
		
		Collections.sort(cores);
		
		for (String crescente : cores) {
			System.out.println(crescente);
		}
	}

}
