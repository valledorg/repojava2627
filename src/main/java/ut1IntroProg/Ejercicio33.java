package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio33 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dime la primera nota: ");
		double nota1 = sc.nextInt();
		System.out.print("Dime la segunda nota: ");
		double nota2 = sc.nextInt();
		
		double notaMedia = (nota1 + nota2)/2;
		System.out.print("Tu nota media es: "+notaMedia);
		
		sc.close();
		
				
	}

}
