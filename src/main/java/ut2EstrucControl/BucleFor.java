package ut2EstrucControl;

public class BucleFor {

	public static void main(String[] args) {
		
		// Bucle for que muestra los números del 2 al 20
		
		for (int i = 2; i <= 20; i++) {
			System.out.println(i);
		}
		
		// variantes que pueden caer
		
		// Solo pares
		
		for (int i = 2; i <= 20; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}

		// Suma de todos los números
		
		int suma = 0;
		for (int i = 2; i <= 20; i++) {
			suma += i;
		}
		System.out.println("La suma es " + suma);
	}

}
