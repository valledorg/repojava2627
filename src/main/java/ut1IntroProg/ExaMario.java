//Plantilla solución examen práctico UT1


//Copia el código a tu eclipse cambiando lo que necesites, como el nombre del alumno


//Pero recuerda que tiene que estar el método calcularImporte para que funcione el JUnitTest


package ut1IntroProg;

import java.util.Scanner;

public class ExaMario {


 // Constantes con los precios de las entradas


 public static final double PRECIO_INFANTIL = 5.5;


 public static final double PRECIO_JUVENIL = 8.2;


 public static final double PRECIO_ADULTO = 12.5;


 public static final double PRECIO_SENIOR = 6.0;


 


 /**


 * Calcula el importe total de las entradas.


 *


 * @param infantiles número de entradas infantiles


 * @param juveniles número de entradas juveniles


 * @param adultos número de entradas de adulto


 * @param seniors número de entradas senior


 * @return importe total a pagar


 */


 public static double calcularImporte(int infantiles, int juveniles,


 int adultos, int seniors) {



 // TODO: Implementar el cálculo del importe total 

	 double dImporte = (infantiles * PRECIO_INFANTIL) + (juveniles * PRECIO_JUVENIL) + (adultos * PRECIO_ADULTO) + (seniors * PRECIO_SENIOR);
	 
	 return dImporte;

 }




 public static void main(String[] args) {

	 Scanner sc = new Scanner(System.in);

 // TODO: Lectura de los datos de entrada
	 
	 System.out.print("Cuantas entradas infantiles: ");
	 int infantiles = sc.nextInt();
	
	 System.out.print("Cuantas entradas juveniles: ");
	 int juveniles = sc.nextInt();
	 
	 System.out.print("Cuantas entradas adultas: ");
	 int adultos = sc.nextInt();
	 
	 System.out.print("Cuantas entradas seniors: ");
	 int seniors = sc.nextInt();
 

 // TODO: Llamar a la función calcular importe

	 double importe = calcularImporte(infantiles, juveniles, adultos, seniors);
 

 // TODO: Imprimir resultado

	 System.out.println("El total del importe es: " + importe + " €");

 
	 sc.close();


 }


 


 


}
