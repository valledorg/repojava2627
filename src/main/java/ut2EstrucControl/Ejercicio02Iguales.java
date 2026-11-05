package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio02Iguales {

	public static void main(String[] args) {
		
		//Escribe un programa que pida dos numeros y muestre al usuario si son iguales 
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduzca un numero: ");
		int num1 = sc.nextInt();
		
		System.out.print("Introduzca otro numero: ");
		int num2 = sc.nextInt();
		
		if (num1 == num2) {
			
			System.out.println("Los numeros son iguales");
			
		}
		else {
			
			System.out.println("Los numeros son diferentes");	
		}
		
		sc.close();
		
		
	}

}
