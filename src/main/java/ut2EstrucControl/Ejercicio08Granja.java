package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio08Granja {

	public static void main(String[] args) {
		/* 1- KILOS COMIDA
		 * 2- ANIMALES
		 * 3- CUANTOS KILOS POR ANIMAL
		 * 
		 * En una granja se compra diariamente una cantidad (comidaDiaria) de comida para los animales. 
		 * El número de animales que alimentar (todos de la misma especie) es numAnimales, 
		 * y sabemos que cada animal come una media de  kilosPorAnimal. 
 		 * Diseña un programa que solicite al usuario los valores anteriores 
 		 * y determine si disponemos de alimento suficiente para cada animal. 
 		 * En caso negativo, ha de calcular cuál es la ración que corresponde a  cada uno de los animales. 
 		 * Nota: Evitar que la aplicacion realice divisiones por cero.
		 */

		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Cantidad de comida: ");
		double comidaDiaria = sc.nextDouble();
		
		System.out.print("Número de animales: ");
		double numAnimales = sc.nextDouble();
		
		System.out.print("Kilos por animal: ");
		double kilosPorAnimal = sc.nextDouble();
		
		double comidaNecesaria = numAnimales * kilosPorAnimal;
		if (comidaDiaria > comidaNecesaria) {
			
			System.out.println("Hay suficiente comida porque hay " + comidaDiaria + " y necesitamos " + comidaNecesaria + " €");

		}
		
		else if (comidaDiaria < comidaNecesaria){
			
			System.out.println("No hay suficiente comida porque necesitamos " + comidaNecesaria + " €");
			System.out.println("La ración por animal es: " + (comidaDiaria/numAnimales));

		}
		
		
		sc.close();
	
		
	}

}
