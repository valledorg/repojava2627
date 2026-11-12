package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio31 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int edad;
		System.out.println("Que edad tienes?: ");
		edad = sc.nextInt();
		
		int edadPróxima = edad + 1;
		System.out.println("El año que viene tendrás: "+edadPróxima);
		
		sc.close();
		
	
	}

}

/* private static int calcularEdadPróxima (int edadPróxima) {
 * 
 *  
return edadPróxima +1;
} 

*/
