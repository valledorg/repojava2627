package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio24ExaIntervalosXXX {
	 
	/**
	 * Método suma
	 * @param int inferior
	 * @param int superior
	 * @return int 
	 * @author JAGD
	 */
	public static int suma(int inferior, int superior) {
		int suma = 0;

		for (int i = inferior; i <= superior; i++) {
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
		
		int suma = suma(inferior, superior);
		int cantidad = superior - inferior + 1;
		
		return (double) suma / cantidad;
	}

	public static void main(String[] args) {
		//TODO: TU CÓDIGO AQUÍ
	}

}
