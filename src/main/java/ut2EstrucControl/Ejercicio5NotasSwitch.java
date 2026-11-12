package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio5NotasSwitch {

	public static void main(String[] args) {

		
		
		Scanner sc = new Scanner(System.in);
		
		int nota;
		System.out.println("¿Que nota?");
		nota = sc.nextInt();
		
		switch (nota) {
		
		case 0,1,2,3,4 ->
			System.out.println("Insuficiente");
		case 5 ->
			System.out.println("Suficiente");
		case 6 -> 
			System.out.println("Bien");
		case 7,8 ->
			System.out.println("Notable");
		case 9,10 ->
			System.out.println("Sobresaliente");
		
		
		}

        sc.close();
	}

}
