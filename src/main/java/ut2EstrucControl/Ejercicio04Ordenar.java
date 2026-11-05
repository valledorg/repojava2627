package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio04Ordenar {

	public static void main(String[] args) {
		
		// Pide tres numeros y los muestra ordenados de mayor a menor usando if-elseif
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduzca el primer número: ");
		int num1 = sc.nextInt();
		
		System.out.print("Introduzca el segundo número: ");
		int num2 = sc.nextInt();
		
		System.out.print("Introduzca el tercer número: ");
		int num3 = sc.nextInt();
		
		if (num1 > num2 && num2 > num3) {
			
			System.out.println("De mayor a menor: "+ num1 + num2 + num3);
			
		}
		else if (num3 > num1 && num1 > num2) {
			
			System.out.println("De mayor a menor: "+ num3 + num1 + num2);	
		}
		else if (num2 > num3 && num3 > num1){
			
			System.out.println("De mayor a menor: " + num2 + num3 + num1);
			
		}
		else if (num1 > num3 && num3 > num2){
		
			System.out.println("De mayor a menor: " + num1 + num3 + num2);
		
		}
		
		else if (num2 > num1 && num1 > num3) {
			
			System.out.println("De mayor a menor: " + num2 + num1 + num3);

		}
		
		else if (num3 > num2 && num2 > num1) {
			
			System.out.println("De mayor a menor: " + num3 + num2 + num1);
			
		}
	
		sc.close();
	}

}
