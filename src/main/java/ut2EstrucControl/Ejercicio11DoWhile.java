package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio11DoWhile {

	public static void main(String[] args) {
		
		// Programa que pide un numero por consola hasta que se introduzca un 0
		// Cuando termina muestra el mayor
		
		Scanner sc = new Scanner(System.in);
		
		// Inicializo con el valor minimo posible
		
		int numero = -1;
		int mayor = Integer.MIN_VALUE;
		
		System.out.println("Introduce un numero, 0 para terminar");
		
		do {
			System.out.print("Introduce un numero: ");
			numero = sc.nextInt();
			if (numero > mayor) {
				mayor = numero;
			}
		} while (numero != 0);		
		
		
		sc.close();
		System.out.println("Fin del programa");
	} //fin main

}
