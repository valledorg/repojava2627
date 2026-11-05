package ut1IntroProg.refuerzo;

import java.util.Scanner;

public class Ejercicio3NumRevesMario {

	 /**
     * Realiza un programa en Java que solicite al usuario un número entero comprendido entre 0 y 99.999.
	A continuación, el programa deberá descomponer el número en sus distintas cifras 
	(unidades, decenas, centenas, unidades de millar y decenas de millar) 
	y mostrarlo escrito al revés, sin utilizar métodos específicos para invertir cadenas.
	Pista: Piensa qué operaciones aritméticas te permiten:
		Obtener la última cifra de un número.
		Eliminar esa última cifra para seguir trabajando con las restantes.
     */
    public static String invertirNumero(int num) {
        String sNumInvertido="";
        
        int u = num % 10; num = num / 10; // 12345 -> 5 y 1234
        int d = num % 10; num = num / 10; // 1234 -> 4 y 123
        int c = num % 10; num = num / 10; // 123 -> 3 y 12
        int um = num % 10;num = num / 10; // 12 -> 2 y 1
        int dm = num % 10; // 1
        
      
        sNumInvertido = "" + u + d + c + um + dm;
        
        return sNumInvertido;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca un número entre 0 y 99999: ");
        int num = sc.nextInt();

        System.out.println(invertirNumero(num));

        sc.close();
    }
}