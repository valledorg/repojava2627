package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio06DiaSemana {

	public static void main(String[] args) {
		// Programa que pide un numero del 1 al 7 y dice el dia que es
		
		Scanner sc = new Scanner(System.in);
		
		//dia introducido por el usuario
		System.out.print("Que numero de dia de la semana? ");
		int dia = sc.nextInt();
		
		switch (dia) {
		
		case 1: 
			System.out.println("Lunes");
			break;
		case 2: 
			System.out.println("Martes");
			break;
		case 3: 
			System.out.println("Miércoles");
			break;
		case 4: 
			System.out.println("Jueves");
			break;
		case 5: 
			System.out.println("Viernes");
			break;
		case 6: 
			System.out.println("Sábado");
			break;
		case 7: 
			System.out.println("Domingo");
			break;
		
			default:
				System.out.println("Escribe un numero del 1 al 7");
				
		}
		
		sc.close();

	}

}
