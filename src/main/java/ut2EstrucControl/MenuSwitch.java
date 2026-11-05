package ut2EstrucControl;

import java.util.Scanner;

public class MenuSwitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("¿Que nota? ");
		int nota = sc.nextInt();
		
		switch (nota) {

		case 0, 1, 2, 3, 4 ->
			System.out.println("Insuficiente");
		case 5 ->
			System.out.println("Suficiente");
		case 6 ->
			System.out.println("Bien");
		case 7, 8 ->
			System.out.println("Notable");
		case 9, 10 ->
			System.out.println("Sobresaliente");
		/*default ->
			*System.out.println("Escribe una nota del 0 al 10"); // cualquier otro valor
		*/
		}
		

        sc.close();
	}
	
}
