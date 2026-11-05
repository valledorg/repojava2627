package ut2EstrucControl;

import java.util.Scanner;

public class Simulacro26 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int kilometros;
		int distanciaTotal = 0;

		do {
			System.out.print("Introduce km recorridos (0 para terminar): ");
			kilometros = sc.nextInt();
			distanciaTotal += kilometros;
		} while (kilometros != 0);

		System.out.println("Distancia total (ida y vuelta): " + (2 * distanciaTotal));

		sc.close();
	}
}