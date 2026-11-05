package ut2EstrucControl;

import java.util.Scanner;

public class Intento {

	/*
	 * Opción 1 (for, del 2 al 20): muestra los múltiplos de 3 que hay en ese rango
	 * y, al terminar, la suma de todos ellos.
	 *
	 * Opción 2 (while, del 21 al 1): muestra los números impares en orden
	 * descendente y, al terminar, cuántos impares has mostrado.
	 */

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int opcion; // opción elegida por el usuario en el menú

		do {
			// Mostramos el menú
			System.out.println("\n1. Bucle for (2 al 20)");
			System.out.println("2. Bucle while (21 al 1)");
			System.out.println("3. Salir");
			System.out.print("Elige una opcion: ");
			opcion = sc.nextInt(); // si escribe letras, salta InputMismatchException

			switch (opcion) {
			case 1:
				int suma = 0; // acumula la suma de los múltiplos de 3

				// Recorre los números del 2 al 20
				for (int i = 2; i <= 20; i++) {
					// Solo actuamos si i es múltiplo de 3
					if (i % 3 == 0) {
						System.out.println(i);
						suma += i;
					}
				}
				System.out.println("La suma es " + suma);
				break;
			case 2:
				int contador = 21; // número actual, baja de 21 a 1
				int cantidadImpares = 0; // cuenta cuántos impares se han mostrado

				// Recorre los números del 21 al 1
				while (contador >= 1) {
					// Solo actuamos si contador es impar
					if (contador % 2 != 0) {
						System.out.println(contador);
						cantidadImpares++; // un impar más
					}
					contador--; // resta 1 para no hacer un bucle infinito
				}
				System.out.println("Hay " + cantidadImpares + " impares");
				break;
			case 3:
				System.out.println("Adios");
				break;
			default:
				System.out.println("Opcion no valida");
			}

		} while (opcion != 3); // se repite hasta elegir salir

		sc.close(); // cerramos el Scanner
	}

}