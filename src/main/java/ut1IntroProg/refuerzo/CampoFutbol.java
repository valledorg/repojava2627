package ut1IntroProg.refuerzo;

import java.util.Scanner;

public class CampoFutbol {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Escribe el número en metros cuadrados: ");
		int superficie = sc.nextInt();
		
		System.out.print("Escribe cuántos campos de futbol son: ");
		int camposFutbol = sc.nextInt();
		
		int areaMinima = 90 * 45;
		int areaMaxima = 120 * 90;
		
		int minMetros = camposFutbol * areaMinima;
		int maxMetros = camposFutbol * areaMaxima;
		
		boolean areaPosible = (superficie >= minMetros) && (superficie <= maxMetros);
		
		String resultado = areaPosible ? "Verdadero" : "Falso";
		
		System.out.print("Resultado: " + resultado);
		
		
		sc.close();
	}

}
