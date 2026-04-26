package collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class exSet {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		Set<Integer> setNum = new HashSet<Integer>();
		
		int n1, n2, n3, n4, n5, n6, n7, n8, n9, n10;
		
		System.out.println("Digite um número que não seja repetido: ");
		n1 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n2 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n3 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n4 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n5 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n6 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n7 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n8 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n9 = leia.nextInt();
		
		System.out.println("Digite um número que não seja repetido: ");
		n10 = leia.nextInt();
		
		
		setNum.add(n1);
		setNum.add(n2);
		setNum.add(n3);
		setNum.add(n4);
		setNum.add(n5);
		setNum.add(n6);
		setNum.add(n7);
		setNum.add(n8);
		setNum.add(n9);
		setNum.add(n10);
		
		Iterator <Integer> isetNum = setNum.iterator();
		
		while (isetNum.hasNext()) {
		System.out.println(isetNum.next());
		}
		
	}

}
