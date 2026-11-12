package ut1IntroProg.refuerzo;

import java.util.Scanner;
/*
 * Un grupo de amigos quiere comprar un regalo de cumpleaños y repartir su coste entre todos los participantes.

    Escribe un programa en Java que solicite al usuario:
	El precio total del regalo (en euros).
	El número de amigos que van a contribuir a la compra.
	Cada amigo deberá aportar una cantidad exacta de euros 
	El programa deberá mostrar:
	Cuántos euros debe pagar cada amigo.
 * */

public class Ejercicio1RegaloMario {
	/**
	 * 
	 * @param precioRegalo
	 * @param numAmigos
	 * @return String
	 */
	public static double calcularReparto(double precioRegalo, int numAmigos) {
		double dPagaCadaUno= precioRegalo / numAmigos;
		return dPagaCadaUno;
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Precio total del regalo en euros: ");
		double precioTotal = sc.nextDouble();
		
		System.out.println("Número de amigos que van a contribuir a la compra: ");
		int numAmigos = sc.nextInt();
		
		double cantidadExacta = calcularReparto(precioTotal, numAmigos);
		System.out.println("Cada amigo deberá aportar una cantidad exacta de: " + cantidadExacta + " €");
		
		sc.close();
		 
	}
}