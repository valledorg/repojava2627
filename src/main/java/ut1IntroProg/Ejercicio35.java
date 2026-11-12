package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio35 {
	
	
	public static boolean esPar(int num) {
		 
		return num % 2 == 0;
		
		}
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Pide un número: ");
		int num = sc.nextInt();
		
		if (num % 2 == 0) {
			System.out.println("El número es par: ");
		
			} else { 
				System.out.println("El número es impar: "); 
			}

		
		sc.close();
	}
}
	// Ejercicio nuestro nivel
	/*public static void main(String[] args) {
				
		System.out.print("Pide un número: ");
		int num = new Scanner(System.in).nextInt();
		boolean bEsPar = esPar(num);
		System.out.println("El número "+num+"es Par="+bEsPar);
	}
	
}
*/
