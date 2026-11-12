package ut2EstrucControl;

public class BucleWhile {

	public static void main(String[] args) {
		
		// Bucle while que muestra los números del 21 al 1
		
		int contador = 21;
		
		while (contador >= 1) {
			System.out.println(contador);
			contador--; // resta 1 en cada vuelta
		}

		// variantes que pueden caer
		
		// Solo impares
		
		contador = 21; // reiniciamos el contador
		while (contador >= 1) {
			if (contador % 2 != 0) {
				System.out.println(contador);
			}
			contador--;
		}
		
		// Suma de todos los números
		
		contador = 21; // reiniciamos otra vez
		int suma = 0; // acumulador de la suma
		while (contador >= 1) {
			suma += contador;
			contador--;
		}
		System.out.println("La suma es " + suma);
		
	}

}
