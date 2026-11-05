package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio14Primos {

	/**
	 * 
	 * @param num int con el numero a validar
	 * @return boolean con el resultado
	 * @author diurno
	 * @since 22/10/2026
	 */

	public static boolean comprobarPrimo(int num) {

		int contador = 2;
		boolean esPrimo = true;
		double raizNum = Math.sqrt(num);
		while (contador < raizNum && esPrimo) {
			System.out.println("El resto de " + num + " / " + contador + " es " + num % contador);
			if (num % contador == 0)
				esPrimo = false;
			contador++;
		}
		return esPrimo;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Introduce un numero: ");
		int iNum = sc.nextInt();
		boolean bNumPrimo = comprobarPrimo(iNum);
		if (bNumPrimo)
			System.out.println("El numero " + iNum + " SI es primo");
		else
			System.out.println("El numero " + iNum + " NO es primo");		
		sc.close();
	}
}
