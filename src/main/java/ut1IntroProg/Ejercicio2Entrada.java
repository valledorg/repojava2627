package ut1IntroProg;

import java.util.Scanner;

public class Ejercicio2Entrada {

	public static void main(String[] args) {
		
		// Vamos a hacer un prog que pida un numero por pantalla y lo muestre
		
		Scanner sc = new Scanner(System.in);
		
		int num ;
		System.out.print("Escribe un número del 1 al 10: ");
		num = sc.nextInt();
		System.out.println("El número leído es : " + num);
		
		
		// Ejercicio para el proximo dia, programa que pida 2 numeros y que muestre la suma, rest,a mult, etc
				
		System.out.print("Escribe el primer número: ");
		double num1 = sc.nextDouble();
				
		System.out.print("Escribe el segundo número: ");
		double num2 = sc.nextDouble();
				
		double suma = num1 + num2;
		double resta = num1 - num2;
		double multiplicacion = num1 * num2;
				
		System.out.println("La suma es: " + suma);
		System.out.println("La resta es: " + resta);
		System.out.println("La multiplicación es: " + multiplicacion);
				
		String resultado = (num2 != 0) ? "" + (num1 / num2) : "No se puede dividir entre cero.";
		System.out.println("La división es: " + resultado);
				
		sc.close();
	}

}