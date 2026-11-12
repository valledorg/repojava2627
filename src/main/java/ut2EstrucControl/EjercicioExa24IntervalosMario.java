package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioExa24IntervalosMario {
	/**
	* Método suma
	* @param int inferior
	* @param int superior
	* @return int 
	* @author JAGD
	*/
	public static int suma(int inferior, int superior) {
	int suma = 0;
	
	System.out.println("Menú del programa del alumno Mario");
	System.out.println("Introduce el límite inferior" + inferior);
	System.out.println("Introduce el límite superior" + superior);

	//TODO: TU CÓDIGO AQUÍ
	
	suma = inferior;
	for (int i = 1; i <= superior; i++) {
		suma += i;
	}
	 
	return suma;
	}
	 
	/**
	* Método media
	* @param int inferior
	* @param int superior
	* @return double 
	* @author JAGD
	*/
	
	public static double media(int inferior, int superior) {
		
	double media = 0;
	
	//TODO: TU CÓDIGO AQUÍ
	
	media = superior / inferior;
	for (int i = superior; i <= inferior; i--) {
		media -= i;
	}
	return media;
	}
	 
	public static void main(String[] args) {
		
	//TODO: TU CÓDIGO AQUÍ
		
		
		Scanner sc = new Scanner(System.in);
		

		// El try envuelve todo el menú
		
		try {

			
			int opcion; // opción elegida por el usuario en el menú
			System.out.println("--- MENÚ ---");
			System.out.println("1. Calcular suma intervalo");
			System.out.println("2. Calcular media intervalo");
			System.out.println("0. Salir");
			System.out.print("Opción: ");
			opcion = sc.nextInt(); // si escribe letras, salta InputMismatchException
			
			do {
				// Mostramos el menú
				


				switch (opcion) {
                
				case 1: {
                	
                    System.out.print("La suma del intervalo es: ");
				}
                    break;
                    
                case 2:
                {
                    System.out.print("La media del intervalo es: ");
                }
                    break;
					
				}

			} while (opcion != 0); // se repite hasta elegir salir

		} catch (InputMismatchException ime) {
			// Se ejecuta si el usuario escribe algo que no es un número entero
			System.err.println("Error: debes introducir un numero entero.");
		} catch (ArithmeticException ae) {
            System.err.println("Error aritmetico.");

		} finally {
			sc.close(); // se cierra siempre, haya error o no
		}
	}
}
