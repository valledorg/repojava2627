package ut2EstrucControl;

import java.util.Scanner;

public class Ejercicio05Notas {

	public static void main(String[] args) {
		// Pide un numero
		// Valida este entre 0 y 10
		// De 0 a 3 muy deficiente; de 3 a 5 deficiente; de 5 a 6 bien; de 6 a 9 notable; de 9 a 10 sobresaliente
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduzca un número: ");
		double num = sc.nextDouble();
		
		if (num >= 0 && num < 3) {
            System.out.println("Muy deficiente");
        } 
        else if (num >= 3 && num < 5) {
            System.out.println("Deficiente");
        } 
        else if (num >= 5 && num < 6) {
            System.out.println("Bien");
        } 
        else if (num >= 6 && num < 9) {
            System.out.println("Notable");
        } 
        else if (num >= 9 && num <= 10) {
            System.out.println("Sobresaliente");
        }

        sc.close();
	}

}
