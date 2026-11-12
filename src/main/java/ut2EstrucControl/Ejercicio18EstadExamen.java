package ut2EstrucControl;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Ejercicio18EstadExamen {
	
	/*Método para las estadisticas de una clase
	 * con un bucle pide 10 notas por consola y al terminar muestra
	 * - Numero de ceros
	 * - Numero de aprobados
	 * - Numero de suspensos
	 * - Media de los aprobados
	 * - Media de los negativos
	 * Como siempre control de errores
	 */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);       

        try {
            int ceros = 0;
            int aprobados = 0;
            int suspensos = 0;
            double sumaAprobados = 0;
            double sumaSuspensos = 0;

            for (int i = 1; i <= 10; i++) {
                double nota;

                // Se repite hasta que la nota sea válida (entre 0 y 10)
                
                do {
                    System.out.print("Introduce la nota " + i + ": ");
                    nota = sc.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println("La nota debe estar entre 0 y 10.");
                    }
                } while (nota < 0 || nota > 10);

                if (nota == 0) {
                    ceros++; // igual que poner: ceros = ceros + 1;
                }

                if (nota >= 5) {
                    aprobados++;
                    sumaAprobados += nota; // igual que poner: sumaAprobados = sumaAprobados + nota;
                } else {
                    suspensos++;
                    sumaSuspensos += nota;
                }
            } // fin for

            System.out.println("/n--- ESTADISTICAS ---");
            System.out.println("Numero de ceros: " + ceros);
            System.out.println("Numero de aprobados: " + aprobados);
            System.out.println("Numero de suspensos: " + suspensos);

            if (aprobados > 0) {
                System.out.println("Media de los aprobados: " + (sumaAprobados / aprobados));
            } else {
                System.out.println("Media de los aprobados: no hay aprobados");
            }

            if (suspensos > 0) {
                System.out.println("Media de los suspensos: " + (sumaSuspensos / suspensos));
            } else {
                System.out.println("Media de los suspensos: no hay suspensos");
            }

        } catch (InputMismatchException ime) {
            System.err.println("Error al leer la nota: debes introducir un numero.");

        } catch (ArithmeticException ae) {
            System.err.println("Error aritmetico.");

        } finally {
            sc.close();
        }

    } // fin main
}
