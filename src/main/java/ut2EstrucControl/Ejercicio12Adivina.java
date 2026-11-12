package ut2EstrucControl;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio12Adivina {

	public static void main(String[] args) {
		// Juego de la adivinanza. Generamos un numero aleatorio entre 1 y 100
		// Pide numero por consola y debe ejecutar un bucle hasta que se adivine
		// Pista: siempre dice si el numero secreto es mayor o menor que el introducido
		
		Scanner sc = new Scanner(System.in);
		
		// 1- numero aleatorio
		
		Random random = new Random();
		final int NUMERO_SECRETO = random.nextInt(100) + 1;
		int numero;
		
		//2 - bucle hasta que adivine el numero
		
		//3 - pedir numero al usuario
		
		// Hacer comprobaciones y si no he acertado decir si > o <


		
		do { 
			System.out.print("Introduce un numero del 1 al 100: ");
			numero = sc.nextInt();
			
			if (numero < NUMERO_SECRETO){
				System.out.println("El numero secreto es mayor");
			}
			else if (numero > NUMERO_SECRETO) {
				System.out.println("El numero secreto es menor");
			} else {
				System.out.println("Has acertado");
			}
			
		} while (numero != NUMERO_SECRETO);
		
		
		sc.close();
		System.out.println("Fin del programa");
	} // fin main

}
