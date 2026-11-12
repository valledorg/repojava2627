package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class IntentoExcepciones {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// El try envuelve todo el menú, como en el ejercicio de las estadísticas
		try {
			int opcion; // opción elegida por el usuario en el menú

			do {
				// Mostramos el menú
				System.out.println("1. Bucle for (2 al 20)");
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

		} catch (InputMismatchException ime) {
			// Se ejecuta si el usuario escribe algo que no es un número entero
			System.err.println("Error: debes introducir un numero entero.");

		} finally {
			sc.close(); // se cierra siempre, haya error o no
		}
	}

}