package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio01Par {

	public static void main(String[] args) {
		
		// uso de if
		// Programa que pìde un numero al usuario y muestra por pantalla si es par o impar
		
		Scanner sc = new Scanner(System.in);
		
		// Numero introducido por el usuario
		System.out.print("Introduzca un número: ");
		int num = sc.nextInt();
		
		if (num % 2 == 0) {
			
			System.out.println("El numero es par");
			
		} else {
			
			System.out.println("El numero es impar");
		}
		
		sc.close();
	}

}
