package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio07Salario {

	public static void main(String[] args) {
		
		
		/* Programa que calcula el salario neto semanal de un rabajador en funcion de las horas trabajadas y sus impuestos
		 * - las primeras 35 horas tarifa normal
		 * - mas de 35 horas a 1.5 la tarifa normal
		 * 
		 * Impuestos:
		 * - los primeros 500 euros libres de impuestos
		 * - los sigueintes 400 25% de impuestos
		 * - los restantes un 45% de impuestos
		 * - Pide por pantalla
		 * - 1: horas trabajadas esta semana
		 * - 2: precio hora tarifa normal
		 * - Muestra por pantalla
		 * - salario bruto, impuestos, salario neto (salario - impuestos)
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dime cuanto cobras a la hora: ");
		double precioHora = sc.nextDouble();
		
		System.out.print("Dime cuantas horas trabajas a la semana: ");
		double horas = sc.nextDouble();
		
		double salarioBruto;
		
		if (horas <= 35) {
			salarioBruto = precioHora * horas;
		} 
		
		else {
			double horasExtra = horas - 35;
			salarioBruto = 35 * precioHora + horasExtra * precioHora * 1.5;
		}
		
		System.out.println("El salario bruto será: " + salarioBruto + " €");

		
		double salarioImpuestos;
		
		if (salarioBruto <= 500) {
			salarioImpuestos = 0;
		}
		
		else if (salarioBruto <= 900) {
			
			salarioImpuestos = (salarioBruto - 500) * 0.25;
			
		}
		
		else {
			
			salarioImpuestos = 400 * 0.25 + (salarioBruto - 900) * 0.45;
			
		}
		
		System.out.println("El salario con impuestos será: " + salarioImpuestos + " €");
		
		double salarioNeto;
		salarioNeto = salarioBruto - salarioImpuestos;
		System.out.println("El salario neto será: " + salarioNeto + " €");
		
		
		sc.close();
	}

}
