package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio17Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Introduce un numero: ");
            int numero = sc.nextInt();

            if (numero < 0) {
                System.out.println("No existe factorial");
            } else {
                int resultado = factorial(numero);
                System.out.print(numero + "! es " + resultado);
            }

        } catch (InputMismatchException ime) {
            System.err.println("Error al leer el numero.");
            
        } catch (ArithmeticException ae) {
            System.err.println("Error aritmetico.");
            
        } finally {
            sc.close();
        }

    } // fin main

    public static int factorial(int num) {

        int resultado = 1;

        for (int i = 1; i <= num; i++) {
            resultado = resultado * i;
        }
        return resultado;

    } // fin factorial

}