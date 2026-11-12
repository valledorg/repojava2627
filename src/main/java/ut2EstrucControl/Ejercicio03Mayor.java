package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio03Mayor {

	public static void main(String[] args) {

		//Escribe un programa que pida dos numeros y muestre el mayor
		
				Scanner sc = new Scanner(System.in);
				
				System.out.print("Introduzca un numero: ");
				int num1 = sc.nextInt();
				
				System.out.print("Introduzca otro numero: ");
				int num2 = sc.nextInt();
				
				if (num1 > num2) {
					
					System.out.println("El primer numero es mayor");
					
				}
				else if (num1 < num2) {
					
					System.out.println("El segundo numero es mayor");	
				}
				else {
					
					System.out.println("Los numeros son iguales");
					
				}
				
				sc.close();
			}
	
	}