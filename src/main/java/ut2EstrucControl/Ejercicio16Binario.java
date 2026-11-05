package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio16Binario {
	
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        
    	try {

            System.out.print("Introduce un número decimal: ");
            int decimal = sc.nextInt();

            if (decimal < 0) {
                System.out.println("El número debe ser positivo.");
            } else {
                System.out.println("El número " + decimal + " en binario es: " + decimalABinario(decimal));
            }

        } catch (InputMismatchException ime) {
            System.err.println("Error al leer el número, debe ser un número entero.");
        }
    	
    	finally {
    		sc.close();
    	}
    }

    public static String decimalABinario(int numero) {

        if (numero == 0) {
            return "0";
        }

        String binario = "";

        while (numero > 0) {
            binario = (numero % 2) + binario;
            numero = numero / 2;
        }

        return binario;
    }
}